package io.hammerhall.springcontext.support;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;
import org.springframework.beans.factory.config.BeanExpressionResolver;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.BeanDefinitionRegistryPostProcessor;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.boot.context.properties.ConfigurationPropertiesBindHandlerAdvisor;
import org.springframework.boot.context.properties.bind.AbstractBindHandler;
import org.springframework.boot.context.properties.bind.BindContext;
import org.springframework.boot.context.properties.bind.BindHandler;
import org.springframework.boot.context.properties.bind.Bindable;
import org.springframework.boot.context.properties.source.ConfigurationPropertyName;
import org.springframework.boot.context.properties.source.ConfigurationPropertySources;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.ResolvableType;
import org.springframework.core.env.ConfigurablePropertyResolver;
import org.springframework.core.env.MutablePropertySources;
import org.springframework.core.env.StandardEnvironment;

/**
 * Стены приложения проверки — общие для {@link ContextTask}, {@link AppTask} и {@link TestTask}. Ставятся до того, как
 * контейнер прочтёт решение, — раньше любого бина ученика.
 *
 * <ul>
 *   <li>{@code #{…}} не вычисляется, и вернуть вычислитель нельзя ({@link LockedBeanFactory});</li>
 *   <li>настоящих переменных среды и свойств машины приложение не видит ({@link OwnEnvironment});</li>
 *   <li>строку контейнер не превращает в файл, поток, адрес, ресурс и класс — ни в бинах, ни в настройках;</li>
 *   <li>автоконфигурации, которые открывают файлы, память или порт, не подключаются ни по списку, ни через
 *       {@code @Import}, ни по имени;</li>
 *   <li>код решения идёт с загрузчиком потока приложения, а не закрытых тестов.</li>
 * </ul>
 */
final class Walls {

    private Walls() {}

    // ------------------------------------------------------------------ строка — не файл

    /** Типы, в которые контейнер не превращает строки. */
    private static final List<Class<?>> REJECTED = List.of(
            java.io.InputStream.class, java.io.Reader.class, java.io.File.class, java.nio.file.Path.class,
            java.net.URL.class, org.springframework.core.io.Resource.class,
            org.springframework.core.io.Resource[].class, org.xml.sax.InputSource.class, Class.class, Class[].class);

    /** Редактор-отказ: превращение строки в такой тип в задаче не нужно. */
    public static final class RejectingEditor extends java.beans.PropertyEditorSupport {
        @Override
        public void setAsText(String text) {
            throw new IllegalArgumentException("Превращение строки в этот тип в задачах кузни закрыто: " + text);
        }
    }

    /** URI — значение: адрес сайта или путь. Другую схему ({@code classpath:}, {@code file:}) Spring стал бы открывать. */
    public static final class SiteAddressEditor extends java.beans.PropertyEditorSupport {
        @Override
        public void setAsText(String text) {
            java.net.URI uri = java.net.URI.create(text.strip());
            if (uri.getScheme() != null
                    && !Set.of("http", "https", "urn").contains(uri.getScheme().toLowerCase(Locale.ROOT))) {
                throw new IllegalArgumentException("Адрес с такой схемой в проверке закрыт: " + text);
            }
            setValue(uri);
        }
    }

    /**
     * Настройки: {@code Binder} открыл бы файл по строке мимо редакторов. Смотрим каждое значение, которое он собирается
     * создать, — поле, элемент списка, значение словаря, вложенный раздел.
     */
    private static final class NoFilesInSettings implements ConfigurationPropertiesBindHandlerAdvisor {

        /** Файлы текстов, общие для всех языков: тип у настройки — ресурс, но задать её нельзя — имя закрыто в {@link SettingsGuard}. */
        private static final ConfigurationPropertyName COMMON_MESSAGES = ConfigurationPropertyName.of("spring.messages.common-messages");

        @Override
        public BindHandler apply(BindHandler handler) {
            return new AbstractBindHandler(handler) {
                @Override
                public <T> Bindable<T> onStart(ConfigurationPropertyName name, Bindable<T> target, BindContext context) {
                    Class<?> closed = closed(target.getType());
                    if (closed != null && !name.equals(COMMON_MESSAGES)) {
                        throw SettingsGuard.refusal("Настройка " + name, "тип " + closed.getSimpleName()
                                + " — Spring открыл бы по ней файл; принимайте строку, число или свою запись");
                    }
                    return super.onStart(name, target, context);
                }
            };
        }

        /** Закрытый тип в самом значении или в том, из чего оно состоит: строка через запятую сразу станет {@code List<File>}. */
        private static Class<?> closed(ResolvableType type) {
            if (type.isArray()) {
                return closed(type.getComponentType());
            }
            Class<?> resolved = type.resolve(Object.class);
            if (REJECTED.stream().anyMatch(closed -> !closed.isArray() && closed.isAssignableFrom(resolved))) {
                return resolved;
            }
            for (ResolvableType part : type.getGenerics()) {
                Class<?> closed = closed(part);
                if (closed != null) {
                    return closed;
                }
            }
            return null;
        }
    }

    // ------------------------------------------------------------------ выражений нет

    /** Фабрика бинов с навсегда выключенным SpEL: сколько бы раз вычислитель ни ставили, его нет. */
    static final class LockedBeanFactory extends DefaultListableBeanFactory {
        @Override
        public void setBeanExpressionResolver(BeanExpressionResolver resolver) {
            super.setBeanExpressionResolver(null);
        }
    }

    // ------------------------------------------------------------------ окружение без машины

    /** Имя источника самого помощника. Узнают его не по имени: {@link GuardedSources.Own}. */
    static final String OWN = "помощник";

    /** Окружение приложения без переменных среды и свойств машины. */
    static class OwnEnvironment extends StandardEnvironment {

        /** Источники — под присмотром сторожа: {@link GuardedSources}. */
        OwnEnvironment() {
            super(new GuardedSources());
            ((GuardedSources) getPropertySources()).belongTo(this);
        }

        @Override
        protected void customizePropertySources(MutablePropertySources sources) {
            // ни systemProperties, ни systemEnvironment: решение видит только своё и то, что дала проверка
        }

        @Override public Map<String, Object> getSystemEnvironment() { return Map.of(); }
        @Override public Map<String, Object> getSystemProperties() { return Map.of(); }

        // Как у приложения Boot: профили называет Boot, а не само окружение; имена настроек — свободной записью.
        @Override protected String doGetActiveProfilesProperty() { return null; }
        @Override protected String doGetDefaultProfilesProperty() { return null; }

        @Override
        protected ConfigurablePropertyResolver createPropertyResolver(MutablePropertySources sources) {
            return ConfigurationPropertySources.createPropertyResolver(sources);
        }
    }

    /**
     * Окружение запускателя ({@code ApplicationContextRunner}): сам Boot в нём не запускается, и слова запуска —
     * {@code spring.profiles.active} — читает окружение, как у настоящего запускателя.
     */
    static final class RunnerEnvironment extends OwnEnvironment {
        @Override protected String doGetActiveProfilesProperty() { return getProperty(ACTIVE_PROFILES_PROPERTY_NAME); }
        @Override protected String doGetDefaultProfilesProperty() { return getProperty(DEFAULT_PROFILES_PROPERTY_NAME); }
    }

    // ------------------------------------------------------------------ закрытые части Boot

    private static final List<String> CLOSED_TYPES = List.of(
            "org.springframework.boot.actuate.autoconfigure.management.", "org.springframework.boot.actuate.management.",
            "org.springframework.boot.actuate.autoconfigure.logging.", "org.springframework.boot.actuate.logging.",
            "org.springframework.boot.actuate.autoconfigure.sbom.", "org.springframework.boot.actuate.sbom.",
            "org.springframework.boot.actuate.autoconfigure.endpoint.jmx.", "org.springframework.boot.actuate.endpoint.jmx.",
            "org.springframework.boot.actuate.autoconfigure.context.ShutdownEndpoint",
            "org.springframework.boot.health.autoconfigure.application.DiskSpace",
            "org.springframework.boot.health.application.DiskSpace",
            "org.springframework.boot.micrometer.metrics.autoconfigure.export.jmx.",
            "org.springframework.boot.autoconfigure.ssl.", "org.springframework.boot.autoconfigure.admin.",
            "org.springframework.boot.autoconfigure.jmx.");

    /**
     * Закрытые части — первым обработчиком; добавлен руками, контейнер зовёт его раньше разбора конфигураций. Смотрит,
     * когда все определения уже есть: {@code @Import} и {@code ImportSelector} решения могли назвать то, чего список
     * проверки не даёт. Тогда же сторож последний раз читает настройки: {@code @PropertySource} уже подключил свой файл.
     */
    private record ClosedParts(ConfigurableApplicationContext context) implements BeanDefinitionRegistryPostProcessor {
        @Override
        public void postProcessBeanDefinitionRegistry(BeanDefinitionRegistry registry) {}

        @Override
        public void postProcessBeanFactory(ConfigurableListableBeanFactory beans) {
            SettingsGuard.checkSources(context.getEnvironment());
            SettingsGuard.checkEnvironment(context.getEnvironment());
            for (String name : beans.getBeanDefinitionNames()) {
                String type = beans.getBeanDefinition(name).getBeanClassName();
                if (type != null && CLOSED_TYPES.stream().anyMatch(type::startsWith)) {
                    throw new AssertionError("Автоконфигурация " + type.substring(type.lastIndexOf('.') + 1)
                            + " в проверке закрыта: она открывает файлы, память или порт.");
                }
            }
        }
    }

    static final String SETTINGS_WALL = "settingsWall";

    /** Поставить стены. Фабрика бинов контекста — {@link LockedBeanFactory}. */
    static void raise(ConfigurableApplicationContext context) {
        ConfigurableListableBeanFactory beans = context.getBeanFactory();
        if (!(beans instanceof LockedBeanFactory) || !(context.getEnvironment() instanceof OwnEnvironment)) {
            throw new IllegalStateException("Приложение проверки — только на своей фабрике бинов и своём окружении");
        }
        for (Class<?> type : REJECTED) {
            beans.registerCustomEditor(type, RejectingEditor.class);
        }
        beans.registerCustomEditor(java.net.URI.class, SiteAddressEditor.class);
        beans.registerSingleton(SETTINGS_WALL, new NoFilesInSettings());
        context.addBeanFactoryPostProcessor(new ClosedParts(context));
    }

    // ------------------------------------------------------------------ загрузчик потока

    static <T> T inLoader(ClassLoader loader, Supplier<T> action) {
        Thread thread = Thread.currentThread();
        ClassLoader previous = thread.getContextClassLoader();
        thread.setContextClassLoader(loader);
        try {
            return action.get();
        } finally {
            thread.setContextClassLoader(previous);
        }
    }

    // ------------------------------------------------------------------ причины

    /** Цепочка причин сверху вниз: первая — сама ошибка, последняя — самая глубокая. */
    static List<Throwable> causes(Throwable failure) {
        List<Throwable> chain = new ArrayList<>();
        for (Throwable t = failure; t != null && !chain.contains(t); t = t.getCause()) {
            chain.add(t);
        }
        return chain;
    }

    static Throwable rootCause(Throwable failure) {
        return causes(failure).getLast();
    }

    /** Отказ помощника внутри ошибки Spring: его показывают ученику как есть; {@code null} — упало само приложение. */
    static AssertionError refusalIn(Throwable failure) {
        for (Throwable t : causes(failure)) {
            if (t instanceof AssertionError refusal) {
                return refusal;
            }
        }
        return null;
    }
}
