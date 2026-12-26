package io.hammerhall.springcontext.support;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.boot.availability.AvailabilityChangeEvent;
import org.springframework.boot.availability.LivenessState;
import org.springframework.boot.availability.ReadinessState;
import org.springframework.boot.context.event.ApplicationFailedEvent;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.context.PayloadApplicationEvent;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.core.Ordered;

/**
 * Запись запуска: события приложения в том порядке, в каком они случились, — вперемешку с тем, что записали объекты
 * проверки через {@link #note}. По ней видно, до или после готовности сработал шаг ученика:
 *
 * <pre>{@code
 * Diary diary = new Diary();
 * try (var app = AppTask.of(Task.Config.class).diary(diary).with(new Doorman(diary::note)).start()) {
 *     assertEquals(List.of(Diary.REFRESHED, Diary.STARTED, Diary.ALIVE, Diary.READY, "Добрый вечер", Diary.ACCEPTING), diary.lines());
 * }
 * }</pre>
 *
 * <p>Событие запись узнаёт раньше любого слушателя решения: строка слушателя стоит после строки события.
 */
public final class Diary {

    /** Контейнер собран: все обычные бины созданы. */
    public static final String REFRESHED = "контейнер собран";
    /** Приложение запущено; шаги запуска ещё впереди. */
    public static final String STARTED = "приложение запущено";
    /** Живо: перезапускать не нужно. */
    public static final String ALIVE = "живо";
    /** Сломано: просит перезапуска. */
    public static final String BROKEN = "сломано";
    /** Шаги запуска закончены, приложение готово. */
    public static final String READY = "приложение готово";
    /** Принимает посетителей. */
    public static final String ACCEPTING = "принимает";
    /** Посетителей не принимает. */
    public static final String REFUSING = "не принимает";
    /** Запуск не удался. */
    public static final String FAILED = "запуск не удался";
    /** Началась остановка. */
    public static final String STOPPING = "остановка";

    private final List<String> lines = new CopyOnWriteArrayList<>();
    private final List<Object> events = new CopyOnWriteArrayList<>();

    /** Дописать строку: её зовут объекты проверки. */
    public void note(String line) { lines.add(line); }

    /** Все строки по порядку — снимок. */
    public List<String> lines() { return List.copyOf(lines); }

    /** Сообщения этого вида, которые прошли по приложению, — по порядку. */
    public <T> List<T> heard(Class<T> type) {
        return events.stream().filter(type::isInstance).map(type::cast).toList();
    }

    /** Слушатель приложения — первым из всех. */
    ApplicationListener<ApplicationEvent> listener() { return new Listener(this); }

    private record Listener(Diary diary) implements ApplicationListener<ApplicationEvent>, Ordered {

        @Override public int getOrder() { return Ordered.HIGHEST_PRECEDENCE; }

        @Override
        public void onApplicationEvent(ApplicationEvent event) {
            Object said = event instanceof PayloadApplicationEvent<?> wrapped ? wrapped.getPayload() : event;
            if (!said.getClass().getName().startsWith("org.springframework.")) {
                diary.events.add(said);
            }
            String line = switch (event) {
                case ContextRefreshedEvent e -> REFRESHED;
                case ApplicationStartedEvent e -> STARTED;
                case ApplicationReadyEvent e -> READY;
                case ApplicationFailedEvent e -> FAILED;
                case ContextClosedEvent e -> STOPPING;
                case AvailabilityChangeEvent<?> e when e.getState() == LivenessState.CORRECT -> ALIVE;
                case AvailabilityChangeEvent<?> e when e.getState() == LivenessState.BROKEN -> BROKEN;
                case AvailabilityChangeEvent<?> e when e.getState() == ReadinessState.ACCEPTING_TRAFFIC -> ACCEPTING;
                case AvailabilityChangeEvent<?> e when e.getState() == ReadinessState.REFUSING_TRAFFIC -> REFUSING;
                default -> null;
            };
            if (line != null) {
                diary.note(line);
            }
        }
    }
}
