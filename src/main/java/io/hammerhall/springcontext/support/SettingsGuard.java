package io.hammerhall.springcontext.support;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.springframework.boot.context.properties.source.ConfigurationPropertyName;
import org.springframework.boot.env.PropertiesPropertySourceLoader;
import org.springframework.boot.env.PropertySourceLoader;
import org.springframework.boot.env.YamlPropertySourceLoader;
import org.springframework.core.env.CompositePropertySource;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.EnumerablePropertySource;
import org.springframework.core.env.PropertySource;
import org.springframework.core.env.SystemEnvironmentPropertySource;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.util.ClassUtils;

/**
 * Настройки решения — не доверенный текст: через них Boot сам открывает файлы, и ни сканер, ни код решения их не
 * называют. Здесь — отказ до запуска, понятным сообщением.
 *
 * <ul>
 *   <li><b>имена</b>: загрузка чужих настроек ({@code spring.config.import} и соседи), источники бинов по адресу,
 *       журнал в файл, баннер из файла, сертификаты. Имя сравнивается так, как его читает Boot:
 *       {@code SPRING.config.IM-PORT} и переменная {@code SPRING_CONFIG_IMPORT} — то же самое;</li>
 *   <li><b>значения</b>: адрес ресурса ({@code file:}, {@code jar:}, {@code classpath*:}, {@code configtree:} …) в любом месте
 *       значения, в том числе умолчанием подстановки {@code ${нет:file:…}}, и выражение {@code #{…}}. Адреса сайтов и
 *       {@code classpath:} — можно.</li>
 * </ul>
 * Проверка идёт по тексту файла; по окружению до чтения файлов — там аргументы, переменные и умолчания запуска, которые
 * тоже мог написать ученик; по готовому окружению, когда подстановки раскрыты: адрес, собранный из двух настроек, в
 * тексте не виден; и ещё дважды — после инициализаторов ученика и после {@code @PropertySource}. Последняя стена — {@link ProjectFiles.Resources}: приложение не открывает ресурс по адресу.
 */
final class SettingsGuard {

    private SettingsGuard() {}

    private static final int MAX_FILE = 64 * 1024;

    /** Настройки, которых у решения нет: каждая — сама и всё, что под ней. */
    private static final List<ConfigurationPropertyName> CLOSED = List.of(
            name("spring.config"), name("spring.main.sources"), name("spring.main.web-application-type"),
            name("spring.main.banner-mode"), name("spring.main.keep-alive"), name("spring.main.register-shutdown-hook"),
            name("spring.main.log-startup-info"), name("spring.banner"), name("spring.pid"), name("spring.ssl"),
            name("spring.application.json"), name("spring.application.admin"), name("spring.test"),
            name("context.initializer"), name("context.listener"), name("logging.config"), name("logging.file"),
            name("logging.logback"), name("logging.log4j2"), name("logging.structured"), name("server.ssl"),
            name("management.server"), name("management.endpoint.sbom"), name("management.endpoint.logfile"),
            name("spring.messages.common-messages"), name("management.endpoint.heapdump"), name("management.endpoint.shutdown"), name("management.health.diskspace"));

    /** Внутри закрытого — то, что нужно: к какому профилю относится документ. */
    private static final ConfigurationPropertyName ACTIVATE = name("spring.config.activate");

    private static final Pattern ADDRESS = Pattern.compile(
            "(?<![\\w.+-])(file|jar|nested|classpath\\*|configtree|jrt|url|war|zip|vfs|vfsfile|ftp|base64)\\s*:",
            Pattern.CASE_INSENSITIVE);

    private static final Pattern EXPRESSION = Pattern.compile("#\\{");

    /** Настройки, где вместо слова или образца годится имя класса: Boot создал бы объект этого класса. */
    private static final List<ConfigurationPropertyName> BY_CLASS = List.of(
            name("spring.jackson.date-format"), name("spring.jackson.property-naming-strategy"));

    private static ConfigurationPropertyName name(String name) {
        return ConfigurationPropertyName.of(name);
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

    /** Источники как есть: имена и нераскрытые значения. Источник {@code own} — помощника. */
    static void checkSources(ConfigurableEnvironment environment, String own) {
        for (PropertySource<?> source : environment.getPropertySources()) {
            if (!source.getName().equals(own)) {
                checkSource(source);
            }
        }
    }

    private static void checkSource(PropertySource<?> source) {
        if (source instanceof CompositePropertySource composite) {
            composite.getPropertySources().forEach(SettingsGuard::checkSource);
        } else if (source instanceof EnumerablePropertySource<?> readable) {
            for (String property : readable.getPropertyNames()) {
                String where = where(source, property);
                checkName(where, property);
                if (source instanceof SystemEnvironmentPropertySource) {
                    checkName(where, property.toLowerCase(Locale.ROOT).replace('_', '.'));     // SPRING_CONFIG_IMPORT
                }
                checkValue(where, property, readable.getProperty(property));
            }
        }
    }

    private static String where(PropertySource<?> source, String property) {
        return source instanceof SystemEnvironmentPropertySource ? "Переменная " + property : "Запуск приложения";
    }

    /** Готовое окружение: все источники, значения — с раскрытыми подстановками. Источник {@code own} — помощника. */
    static void checkEnvironment(ConfigurableEnvironment environment, String own) {
        for (PropertySource<?> source : environment.getPropertySources()) {
            if (source.getName().equals(own) || !(source instanceof EnumerablePropertySource<?> readable)) {
                continue;
            }
            for (String property : readable.getPropertyNames()) {
                if (!(readable.getProperty(property) instanceof CharSequence raw)) {
                    continue;
                }
                String resolved;
                try {
                    resolved = environment.resolvePlaceholders(raw.toString());
                } catch (IllegalArgumentException cyclic) {
                    continue;                       // подстановка по кругу: приложение упадёт само, с понятной ошибкой
                }
                checkValue("Настройки приложения", property, resolved);
            }
        }
    }

    static void checkName(String where, String property) {
        ConfigurationPropertyName name = ConfigurationPropertyName.adapt(property, '.');
        if (ACTIVATE.isAncestorOf(name)) {
            return;
        }
        for (ConfigurationPropertyName closed : CLOSED) {
            if (closed.equals(name) || closed.isAncestorOf(name)) {
                throw refusal(where, "настройка " + property + " в проверке закрыта");
            }
        }
    }

    static void checkValue(String where, String property, Object value) {
        if (value == null) {
            return;
        }
        String text = value.toString();
        if (ADDRESS.matcher(text.toLowerCase(Locale.ROOT)).find()) {
            throw refusal(where, "в настройке " + property + " — адрес файла; решение в проверке файлов не открывает");
        }
        if (BY_CLASS.contains(ConfigurationPropertyName.adapt(property, '.')) && ClassUtils.isPresent(text.strip(), null)) {
            throw refusal(where, "в настройке " + property + " — имя класса; в проверке она принимает слово или образец");
        }
        if (EXPRESSION.matcher(text).find()) {
            throw refusal(where, "в настройке " + property + " — выражение #{…}; в проверке выражения выключены");
        }
    }

    static AssertionError refusal(String where, String why) {
        return new AssertionError(where + ": " + why + ".");
    }

    static String firstLines(String text, int lines) {
        return text == null ? "без пояснения" : String.join("\n", text.lines().limit(lines).toList());
    }
}
