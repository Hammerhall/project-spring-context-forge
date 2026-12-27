package io.hammerhall.springcontext.support;

import java.io.IOException;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Currency;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.springframework.boot.context.properties.source.ConfigurationPropertyName;
import org.springframework.boot.context.properties.source.ConfigurationPropertySource;
import org.springframework.boot.context.properties.source.IterableConfigurationPropertySource;
import org.springframework.boot.env.PropertiesPropertySourceLoader;
import org.springframework.boot.env.PropertySourceLoader;
import org.springframework.boot.env.YamlPropertySourceLoader;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.EnumerablePropertySource;
import org.springframework.core.env.MapPropertySource;
import org.springframework.core.env.PropertySource;
import org.springframework.core.env.StandardEnvironment;
import org.springframework.core.env.SystemEnvironmentPropertySource;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.util.ClassUtils;
import org.springframework.util.ConcurrentReferenceHashMap;
import org.springframework.util.unit.DataSize;

/**
 * Настройки решения — не доверенный текст: через них Boot сам открывает файлы, и ни сканер, ни код решения их не
 * называют. Здесь — отказ до запуска, понятным сообщением.
 *
 * <ul>
 *   <li><b>имена</b>: загрузка чужих настроек ({@code spring.config.import} и соседи), источники бинов по адресу,
 *       журнал в файл, баннер из файла, сертификаты. Имя сравнивается так, как его читает Boot:
 *       {@code SPRING.config.IM-PORT}, переменные {@code SPRING_CONFIG_IMPORT} и, для {@code banner-mode},
 *       {@code SPRING_MAIN_BANNER_MODE} — то же самое;</li>
 *   <li><b>значения</b>: адрес ресурса ({@code file:}, {@code jar:}, {@code classpath*:}, {@code configtree:} …) в любом месте
 *       значения, в том числе умолчанием подстановки {@code ${нет:file:…}}, и выражение {@code #{…}}. Адреса сайтов и
 *       {@code classpath:} — можно. Само значение — текст, число, да или нет, список из них; объект ученика — отказ: это
 *       код, и отвечать он волен каждый раз по-своему.</li>
 * </ul>
 * Проверка идёт по тексту файла; по окружению до чтения файлов — там аргументы, переменные и умолчания запуска, которые
 * тоже мог написать ученик; по готовому окружению, когда подстановки раскрыты: адрес, собранный из двух настроек, в
 * тексте не виден; и ещё дважды — после инициализаторов ученика и после {@code @PropertySource}. А каждую строку, которую
 * кто-то читает, сторож смотрит ещё и в миг чтения — {@link GuardedSources}: источник ученика — код и волен отвечать
 * каждый раз по-своему. Последняя стена — {@link ProjectFiles.Resources}: приложение не открывает ресурс по адресу.
 */
final class SettingsGuard {

    private SettingsGuard() {}

    private static final int MAX_FILE = 64 * 1024;

    /** Настройки, которых у решения нет: каждая — сама и всё, что под ней. */
    private static final List<String> NAMES = List.of(
            "spring.config", "spring.main.sources", "spring.main.web-application-type", "spring.main.banner-mode",
            "spring.main.keep-alive", "spring.main.register-shutdown-hook", "spring.main.log-startup-info", "spring.banner",
            "spring.pid", "spring.ssl", "spring.application.json", "spring.application.admin", "spring.test",
            "context.initializer", "context.listener", "logging.config", "logging.file", "logging.logback", "logging.log4j2",
            "logging.structured", "server.ssl", "management.server", "management.endpoint.sbom", "management.endpoint.logfile",
            "spring.messages.common-messages", "management.endpoint.heapdump", "management.endpoint.shutdown",
            "management.health.diskspace");

    /**
     * Закрытое поимённо — для источника, который своих имён не называет: спросить его «есть ли что-нибудь под
     * {@code spring.config}» нельзя. Чего здесь нет, сторож увидит, когда это имя прочтут, — {@link GuardedSources}.
     */
    private static final String[] BY_NAME = Stream.concat(NAMES.stream(), Stream.of(
            "spring.config.import", "spring.config.location", "spring.config.additional-location", "spring.config.name",
            "spring.banner.location", "spring.pid.file", "logging.file.name", "logging.file.path")).toArray(String[]::new);

    /** Внутри закрытого — то, что нужно: к какому профилю относится документ. */
    private static final ConfigurationPropertyName ACTIVATE = ConfigurationPropertyName.of("spring.config.activate");

    private static final Pattern ADDRESS = Pattern.compile(
            "(?<![\\w.+-])(file|jar|nested|classpath\\*|configtree|jrt|url|war|zip|vfs|vfsfile|ftp|base64)\\s*:",
            Pattern.CASE_INSENSITIVE);

    private static final Pattern EXPRESSION = Pattern.compile("#\\{");

    /** Настройки, где вместо слова или образца годится имя класса: Boot создал бы объект этого класса. */
    private static final List<String> BY_CLASS = List.of("spring.jackson.date-format", "spring.jackson.property-naming-strategy");

    /** Чем имя оказывается для Boot. */
    private enum Meaning {
        OPEN(List.of()), CLASS(BY_CLASS), CLOSED(NAMES);

        /**
         * Имена, как их ищет Boot. Чёрточку в имени переменной среды он понимает двояко: {@code banner-mode} — и
         * {@code BANNERMODE}, и, по старому обычаю, {@code BANNER_MODE}.
         */
        private final List<ConfigurationPropertyName> names;

        Meaning(List<String> names) {
            this.names = names.stream().flatMap(name -> Stream.of(name, name.replace('-', '.'))).distinct()
                    .map(ConfigurationPropertyName::of).toList();
        }

        boolean covers(ConfigurationPropertyName name) {
            return !ACTIVATE.isAncestorOf(name) && names.stream().anyMatch(one -> one.equals(name) || one.isAncestorOf(name));
        }
    }

    /** Файл решения — до запуска. */
    static void checkFile(String file, String text) {
        if (text.length() > MAX_FILE) {
            throw refusal(file, "файл больше " + MAX_FILE / 1024 + " КБ");
        }
        PropertySourceLoader loader = file.endsWith(".properties")
                ? new PropertiesPropertySourceLoader() : new YamlPropertySourceLoader();
        List<PropertySource<?>> documents;
        try {
            documents = loader.load(file, new ByteArrayResource(text.getBytes(StandardCharsets.UTF_8), file));
        } catch (IOException | RuntimeException e) {
            throw refusal(file, "не разобрать — " + firstLines(e.getMessage(), 6));
        }
        for (PropertySource<?> document : documents) {
            for (String property : ((EnumerablePropertySource<?>) document).getPropertyNames()) {
                checkName(file, property);
                checkValue(file, property, document.getProperty(property));
            }
        }
    }

    /**
     * Все источники, строка за строкой: имена и нераскрытые значения. Это ранний отказ, с понятным сообщением; сама стена
     * стоит на чтении — {@link GuardedSources}, поэтому здесь довольно всё прочесть.
     */
    static void checkSources(ConfigurableEnvironment environment) {
        for (PropertySource<?> source : sources(environment)) {
            if (source instanceof GuardedSources.Watched) {
                for (String property : source instanceof EnumerablePropertySource<?> list ? list.getPropertyNames() : BY_NAME) {
                    source.getProperty(property);
                }
            }
        }
    }

    /** Источники приложения. Окружение подменили — отказ: в чужом нет ни присмотра, ни стен. */
    static GuardedSources sources(ConfigurableEnvironment environment) {
        if (environment instanceof Walls.OwnEnvironment && environment.getPropertySources() instanceof GuardedSources guarded) {
            return guarded;
        }
        throw refusal("Запуск приложения", "окружение подменили; чтобы добавить настройки, добавьте в него свой источник");
    }

    /**
     * Одна строка источника, которую сейчас прочли. Отдаёт то, что посмотрели: дальше идёт не объект ученика, а
     * прочтённое, второго прочтения у него нет.
     *
     * @param prefix приставка переменных или {@code null}: с приставкой {@code lamp} настройку {@code spring.config.import}
     *               Boot читает из {@code LAMP_SPRING_CONFIG_IMPORT}
     * @param ours   что под этим именем у помощника: решение вправе переписать источники под другим именем, и строка
     *               помощника с его же значением — не настройка решения. Сравнивает значение помощника: {@code equals} у
     *               значения ученика — код ученика
     */
    static Object checkLine(String where, String property, ConfigurationPropertyName prefix, Object value, Object ours) {
        if (value == null) {
            return null;
        }
        Object seen = value instanceof CharSequence text ? String.valueOf((Object) text.toString()) : value;
        if (ours != null && ours.equals(seen)) {
            return seen;
        }
        return new Line(where, property, open(where, property, prefix)).plain(seen);
    }

    /** Строка с открытым именем: осталось посмотреть на значение. */
    private record Line(String where, String property, Meaning name) {

        /** Значение без чужого кода: текст — строкой, список, словарь и массив — своей копией из таких же значений. */
        Object plain(Object value) {
            return switch (value) {
                case null -> null;
                case CharSequence text -> {
                    String seen = String.valueOf((Object) text.toString());
                    check(seen);
                    yield seen;
                }
                case Map<?, ?> lines -> {
                    Map<Object, Object> seen = new LinkedHashMap<>();
                    lines.forEach((key, line) -> seen.put(plain(key), plain(line)));
                    yield seen;
                }
                case Set<?> many -> new LinkedHashSet<>(all(many));
                case Collection<?> many -> all(many);
                case Object[] many -> all(Arrays.asList(many)).toArray(many instanceof String[] ? new String[0] : new Object[0]);
                default -> {
                    if (!simple(value)) {
                        throw refusal(where, "в настройке " + property + " — " + kind(value.getClass())
                                + "; значение настройки — строка, число, да или нет");
                    }
                    check(value.toString());
                    yield value;
                }
            };
        }

        private List<Object> all(Collection<?> many) {
            List<Object> seen = new ArrayList<>();
            many.forEach(one -> seen.add(plain(one)));
            return seen;
        }

        void check(String text) {
            if (ADDRESS.matcher(text.toLowerCase(Locale.ROOT)).find()) {
                throw refusal(where, "в настройке " + property + " — адрес файла; решение в проверке файлов не открывает");
            }
            if (name == Meaning.CLASS && ClassUtils.isPresent(text.strip(), null)) {
                throw refusal(where, "в настройке " + property + " — имя класса; в проверке она принимает слово или образец");
            }
            if (EXPRESSION.matcher(text).find()) {
                throw refusal(where, "в настройке " + property + " — выражение #{…}; в проверке выражения выключены");
            }
        }
    }

    /** Кроме чисел и дат: неизменные значения самой Java и Spring. */
    private static final Set<Class<?>> SIMPLE = Set.of(Boolean.class, Character.class, Locale.class, UUID.class, Currency.class,
            URI.class, DataSize.class);

    /** Значение, у которого нет кода ученика: класс — из самой Java, перечисление — без своего {@code toString}. */
    private static boolean simple(Object value) {
        Class<?> type = value.getClass();
        if (value instanceof Enum<?>) {
            try {
                return type.getName().startsWith("org.springframework.")
                        || type.getClassLoader() == null || type.getMethod("toString").getDeclaringClass() == Enum.class;
            } catch (NoSuchMethodException e) {
                throw new IllegalStateException(e);
            }
        }
        return SIMPLE.contains(type) || type.getClassLoader() == null && (value instanceof Number || value instanceof Charset
                || type.isArray() || type.getPackageName().equals("java.time"));      // массив — уже только чисел и знаков
    }

    private static String kind(Class<?> type) {
        return type.isHidden() ? "лямбда" : type.isAnonymousClass() ? "объект безымянного класса" : "объект класса " + type.getSimpleName();
    }

    /** Готовое окружение: все источники, значения — с раскрытыми подстановками. */
    static void checkEnvironment(ConfigurableEnvironment environment) {
        for (PropertySource<?> source : sources(environment)) {
            if (source instanceof GuardedSources.Own || !(source instanceof EnumerablePropertySource<?> readable)) {
                continue;
            }
            for (String property : readable.getPropertyNames()) {
                if (!(readable.getProperty(property) instanceof String raw)) {
                    continue;
                }
                String resolved;
                try {
                    resolved = environment.resolvePlaceholders(raw);
                } catch (IllegalArgumentException cyclic) {
                    continue;                       // подстановка по кругу: приложение упадёт само, с понятной ошибкой
                }
                checkValue("Настройки приложения", property, resolved);
            }
        }
    }

    static void checkName(String where, String property) { open(where, property, null); }

    static void checkValue(String where, String property, Object value) {
        if (value != null) {
            new Line(where, property, meaning(property, null)).check(value.toString());
        }
    }

    /** Имя, которое решению можно; закрытое — отказ. */
    private static Meaning open(String where, String property, ConfigurationPropertyName prefix) {
        Meaning name = prefix == null ? KNOWN.computeIfAbsent(property, one -> meaning(one, null)) : meaning(property, prefix);
        if (name == Meaning.CLOSED) {
            throw refusal(where, "настройка " + property + " в проверке закрыта");
        }
        return name;
    }

    /** Имена, которые уже разобрали: одну строку приложение читает десятки раз. */
    private static final Map<String, Meaning> KNOWN = new ConcurrentReferenceHashMap<>();

    /**
     * Имя во всех записях, какие понимает Boot: свободной и записью переменной среды. Разбирает его сам Boot, иначе сторож
     * и Boot однажды разошлись бы: {@code SPRING_MAIN_BANNER.MODE} для него — тоже {@code banner-mode}.
     */
    private static Meaning meaning(String property, ConfigurationPropertyName prefix) {
        List<ConfigurationPropertyName> names = new ArrayList<>();
        for (String name : List.of(property, property.toLowerCase(Locale.ROOT).replace('_', '.'))) {
            Map<String, Object> line = Map.of(name, "");
            read(new MapPropertySource("строка", line)).forEach(names::add);
            read(new SystemEnvironmentPropertySource(StandardEnvironment.SYSTEM_ENVIRONMENT_PROPERTY_SOURCE_NAME, line)).forEach(names::add);
        }
        if (prefix != null) {
            names.addAll(names.stream().filter(prefix::isAncestorOf).map(name -> name.subName(prefix.getNumberOfElements())).toList());
        }
        return names.stream().anyMatch(Meaning.CLOSED::covers) ? Meaning.CLOSED
                : names.stream().anyMatch(Meaning.CLASS::covers) ? Meaning.CLASS : Meaning.OPEN;
    }

    /** Имена источника, как их прочёл Boot. */
    private static Iterable<ConfigurationPropertyName> read(EnumerablePropertySource<?> source) {
        return (IterableConfigurationPropertySource) ConfigurationPropertySource.from(source);
    }

    static AssertionError refusal(String where, String why) {
        return new AssertionError(where + ": " + why + ".");
    }

    static String firstLines(String text, int lines) {
        return text == null ? "без пояснения" : String.join("\n", text.lines().limit(lines).toList());
    }
}
