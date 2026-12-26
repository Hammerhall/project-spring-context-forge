package io.hammerhall.springcontext.support;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.AppenderBase;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.boot.logging.LogFile;
import org.springframework.boot.logging.LogLevel;
import org.springframework.boot.logging.LoggerConfiguration;
import org.springframework.boot.logging.LoggingInitializationContext;
import org.springframework.boot.logging.LoggingSystem;

/**
 * Журнал приложения в памяти: строки, их уровень, чей это журнал и пометки ({@code MDC}). Уровни ставит сам Boot — по
 * {@code logging.level.…} и {@code logging.group.…} из настроек; файлов и вывода на экран нет.
 *
 * <pre>{@code
 * try (var app = AppTask.of(Task.class).with(new Navigator()).journal().start()) {
 *     app.bean(Navigator.class).plot("SU-1");
 *     assertEquals(List.of("курс проложен"), app.journal().texts(Navigator.class));
 * }
 * }</pre>
 *
 * <p>Журнал один на всю JVM. Поэтому обычно он молчит, включается только у приложения, которое его попросило, и до его
 * остановки занят им; второе приложение с журналом в это время не поднимется — отказом, а не путаницей в строках. После
 * остановки уровни, строки и пометки убраны: соседние тесты журнала не видят.
 */
public final class Journal {

    /** Строка журнала. {@code level} — {@code DEBUG}, {@code INFO}, {@code WARN}, {@code ERROR}; {@code mdc} — пометки. */
    public record Line(String level, String logger, String text, Map<String, String> mdc) {}

    private static final LoggerContext CONTEXT;

    static {
        System.setProperty(LoggingSystem.SYSTEM_PROPERTY, Hook.class.getName());
        CONTEXT = (LoggerContext) LoggerFactory.getILoggerFactory();
        CONTEXT.reset();
        root().setLevel(Level.OFF);
    }

    /** У кого журнал сейчас. */
    private static final AtomicReference<Journal> OWNER = new AtomicReference<>();

    private final List<Line> lines = new CopyOnWriteArrayList<>();
    private final Appender appender = new Appender();

    Journal() {}

    /** Журнал молчит, пока его не попросят: иначе всё, что пишет Spring, пошло бы на экран. Повторный вызов ничего не делает. */
    static void silence() {}

    private static Logger root() { return CONTEXT.getLogger(org.slf4j.Logger.ROOT_LOGGER_NAME); }

    /** Все строки по порядку — снимок. */
    public List<Line> lines() { return List.copyOf(lines); }

    /** Строки журнала с таким именем и тех, что под ним: {@code house.nav} — и {@code house.nav.Radar}. */
    public List<Line> lines(String logger) {
        return lines.stream().filter(l -> l.logger.equals(logger) || l.logger.startsWith(logger + ".")).toList();
    }

    /** Тексты строк, которые записал этот класс. */
    public List<String> texts(Class<?> logger) { return lines(logger.getName()).stream().map(Line::text).toList(); }

    /** Забыть записанное: дальше — с чистого листа. */
    public void clear() { lines.clear(); }

    // ------------------------------------------------------------------ чей журнал

    void take() {
        if (!OWNER.compareAndSet(null, this)) {
            throw new IllegalStateException("Журнал занят другим приложением проверки: остановите его раньше");
        }
        MDC.clear();
        appender.setContext(CONTEXT);
        appender.start();
        root().addAppender(appender);
        root().setLevel(Level.INFO);                       // как у Boot без настроек
    }

    void release() {
        if (OWNER.get() == this) {
            root().detachAppender(appender);
            appender.stop();
            CONTEXT.getLoggerList().forEach(logger -> logger.setLevel(logger == root() ? Level.OFF : null));
            MDC.clear();
            OWNER.set(null);
        }
    }

    /**
     * Пометки строки — снимок. Пометки со значением {@code null} в нём нет, а журнал её печатает: {@code paper=null} по образцу
     * {@code %X}, {@code "paper":null} в виде JSON. Снята ли пометка на самом деле, видно по {@code MDC.getCopyOfContextMap()}.
     */
    private static Map<String, String> marks(Map<String, String> now) {
        return now.entrySet().stream().filter(mark -> mark.getValue() != null)
                .collect(Collectors.toUnmodifiableMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    private final class Appender extends AppenderBase<ILoggingEvent> {
        @Override
        protected void append(ILoggingEvent event) {
            lines.add(new Line(event.getLevel().toString(), event.getLoggerName(), event.getFormattedMessage(),
                    marks(event.getMDCPropertyMap())));
        }
    }

    /**
     * То, через что Boot управляет журналом. Приложение без журнала получает пустышку: её уровни никуда не попадают.
     * Какое приложение запускается, видно по его загрузчику.
     */
    static final class Hook extends LoggingSystem {

        private final boolean active;

        Hook(ClassLoader application) {
            Journal journal = application instanceof ProjectFiles.Loader loader ? loader.journal : null;
            this.active = journal != null && OWNER.get() == journal;
        }

        @Override public void beforeInitialize() {}

        /** Своего файла настроек и файла журнала здесь не бывает — даже если их назвали. */
        @Override public void initialize(LoggingInitializationContext context, String configLocation, LogFile logFile) {}

        @Override
        public void setLogLevel(String loggerName, LogLevel level) {
            if (active) {
                boolean isRoot = loggerName == null || loggerName.isEmpty() || ROOT_LOGGER_NAME.equalsIgnoreCase(loggerName);
                (isRoot ? root() : CONTEXT.getLogger(loggerName)).setLevel(level == null ? null
                        : level == LogLevel.FATAL ? Level.ERROR : Level.toLevel(level.name()));
            }
        }

        @Override public List<LoggerConfiguration> getLoggerConfigurations() { return List.of(); }
        @Override public LoggerConfiguration getLoggerConfiguration(String loggerName) { return null; }
    }
}
