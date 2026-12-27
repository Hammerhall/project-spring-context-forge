package io.hammerhall.springcontext.support;

import io.micrometer.core.instrument.MeterRegistry;
import java.time.Clock;
import java.time.Duration;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import org.springframework.boot.ApplicationContextFactory;
import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.actuate.info.InfoContributor;
import org.springframework.boot.actuate.info.InfoEndpoint;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.context.LifecycleProperties;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.context.event.ApplicationEnvironmentPreparedEvent;
import org.springframework.boot.health.actuate.endpoint.CompositeHealthDescriptor;
import org.springframework.boot.health.actuate.endpoint.HealthDescriptor;
import org.springframework.boot.health.actuate.endpoint.HealthEndpoint;
import org.springframework.boot.health.actuate.endpoint.IndicatedHealthDescriptor;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ApplicationListener;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.GenericApplicationContext;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;
import org.springframework.core.env.MutablePropertySources;
import org.springframework.core.env.StandardEnvironment;
import org.springframework.core.env.SystemEnvironmentPropertySource;

/**
 * Помощник закрытых тестов: приложение Spring Boot из классов решения — без веба, без сети и без диска.
 *
 * <pre>{@code
 * try (var app = AppTask.of(AirCode0014.Config.class)
 *         .with(BaggageDesk.class, CheckInScale.class)
 *         .file("application.yml", "baggage: {limit: 23, fee: 700}")
 *         .start()) {
 *     assertEquals(700, app.bean(BaggageDesk.class).fee(24));
 * }
 * }</pre>
 *
 * <p>Запускает настоящий {@link SpringApplication}: окружение, профили, {@code application.yml}, события и шаги запуска,
 * готовность, остановка — как у приложения. Автоконфигурации — короткий список ({@link Kit}), выбор внутри него —
 * порядок, условия, исключения — настоящий. Язык и пояс машины закреплены (русский и UTC), чтобы разбор дат не зависел от
 * того, где идёт проверка; другие — {@link Builder#locale} и {@link Builder#zone}.
 *
 * <p><b>Изоляция</b> — та же, что у {@link ContextTask} ({@link Walls}). Сверх того: настройки проходят
 * {@link SettingsGuard}, ресурс по адресу не открывается, настоящих переменных среды и свойств машины приложение не видит.
 *
 * <p>Язык, пояс и журнал — одни на всю JVM: помощник ставит их на старте и возвращает при остановке. Поэтому приложения
 * закрывают в порядке, обратном запуску, — {@code try (…)} так и делает.
 */
public final class AppTask extends RunningApp {

    static {
        Journal.silence();
    }

    /** Наборы автоконфигураций. {@link #BASE} есть всегда. */
    public enum Kit {
        /** То, что есть в любом приложении Boot: подстановка {@code ${…}}, настройки, готовность, фоновая работа, прокси. */
        BASE(
                "org.springframework.boot.autoconfigure.aop.AopAutoConfiguration",
                "org.springframework.boot.autoconfigure.availability.ApplicationAvailabilityAutoConfiguration",
                "org.springframework.boot.autoconfigure.context.ConfigurationPropertiesAutoConfiguration",
                "org.springframework.boot.autoconfigure.context.LifecycleAutoConfiguration",
                "org.springframework.boot.autoconfigure.context.PropertyPlaceholderAutoConfiguration",
                "org.springframework.boot.autoconfigure.task.TaskExecutionAutoConfiguration",
                "org.springframework.boot.autoconfigure.task.TaskSchedulingAutoConfiguration"),
        /** Здоровье: части, группы, живость и готовность. */
        HEALTH(
                "org.springframework.boot.health.autoconfigure.actuate.endpoint.AvailabilityProbesAutoConfiguration",
                "org.springframework.boot.health.autoconfigure.actuate.endpoint.HealthEndpointAutoConfiguration",
                "org.springframework.boot.health.autoconfigure.application.AvailabilityHealthContributorAutoConfiguration",
                "org.springframework.boot.health.autoconfigure.contributor.HealthContributorAutoConfiguration",
                "org.springframework.boot.health.autoconfigure.registry.HealthContributorRegistryAutoConfiguration"),
        /** Разборщик JSON — {@code JsonMapper}, один на приложение; настройки — {@code spring.jackson}. */
        JSON("org.springframework.boot.jackson.autoconfigure.JacksonAutoConfiguration"),
        /** Справка о приложении. */
        INFO("org.springframework.boot.actuate.autoconfigure.info.InfoContributorAutoConfiguration"),
        /** Счётчики в памяти и наблюдения. */
        METRICS(
                "org.springframework.boot.micrometer.metrics.autoconfigure.CompositeMeterRegistryAutoConfiguration",
                "org.springframework.boot.micrometer.metrics.autoconfigure.MetricsAutoConfiguration",
                "org.springframework.boot.micrometer.metrics.autoconfigure.export.simple.SimpleMetricsExportAutoConfiguration",
                "org.springframework.boot.micrometer.observation.autoconfigure.ObservationAutoConfiguration");

        final List<String> names;

        Kit(String... names) { this.names = List.of(names); }
    }

    /**
     * Начать сборку.
     *
     * @param roots классы решения, из которых поднимается приложение: конфигурации и компоненты. Класс самой задачи (не
     *              вложенный) бином не становится: из него берут только файлы {@link ResourceFile} — для задач, где ученик
     *              пишет одни настройки
     */
    public static Builder of(Class<?>... roots) {
        if (roots.length == 0) {
            throw new IllegalArgumentException("Нужен класс решения");
        }
        return new Builder(List.of(roots));
    }

    /** Сборка приложения. Порядок вызовов не важен; {@link #start()} — в конце. */
    public static final class Builder {

        private final List<Class<?>> roots;
        private final Map<String, Object> beans = new LinkedHashMap<>();
        private final Map<String, Class<?>> types = new LinkedHashMap<>();
        private final Map<String, String> files = new LinkedHashMap<>();
        private final Map<String, UnaryOperator<String>> edits = new LinkedHashMap<>();
        private final Map<String, Object> variables = new LinkedHashMap<>();
        private final Map<String, Object> settings = new LinkedHashMap<>();
        private final Map<String, Object> defaults = new LinkedHashMap<>();
        private final List<String> arguments = new ArrayList<>();
        private final Set<String> autoConfigurations = new LinkedHashSet<>(Kit.BASE.names);
        private final List<String> hidden = new ArrayList<>();
        private final List<Class<?>> nearby = new ArrayList<>();
        private Consumer<SpringApplicationBuilder> launch = builder -> {};
        private Locale locale = Locale.of("ru", "RU");
        private String zone = "UTC";
        private Diary diary = new Diary();
        private boolean journal;

        private Builder(List<Class<?>> roots) { this.roots = roots; }

        // -------------------------------------------------------------- окружение

        /**
         * Окружение: готовый объект станет синглтоном, класс — бином, который создаст сам контейнер. Стоят раньше решения
         * и раньше автоконфигураций.
         */
        public Builder with(Object... environment) {
            for (Object part : environment) {
                Class<?> type = part instanceof Class<?> c ? c : part.getClass();
                named("core" + (beans.size() + types.size()) + type.getSimpleName(), part);
            }
            return this;
        }

        /** То же под своим именем — когда имя что-то решает. */
        public Builder named(String name, Object part) {
            if (beans.containsKey(name) || types.containsKey(name)) {
                throw new IllegalArgumentException("Бин " + name + " уже есть");
            }
            if (part instanceof Class<?> type) {
                types.put(name, type);
            } else {
                beans.put(name, part);
            }
            return this;
        }

        /** Часы приложения — бин {@link Clock}. */
        public Builder clock(Clock clock) { return named("clock", clock); }

        /** Расписание на ручных часах вместо настоящего планировщика. */
        public Builder schedule(HandSchedule schedule) { return named("taskScheduler", schedule); }

        /** Классы проверки, которые найдёт {@code @ComponentScan} решения: они «лежат в том же пакете». */
        public Builder nearby(Class<?>... types) {
            nearby.addAll(List.of(types));
            return this;
        }

        // -------------------------------------------------------------- настройки

        /** Файл проекта от проверки — в дополнение к файлам решения. */
        public Builder file(String path, String text) {
            files.put(path, text);
            return this;
        }

        /**
         * Файл решения, в котором проверка что-то поменяла или дописала, — как поменяли бы его потом другие люди:
         * {@code edited("application.yml", text -> text.replace("люстра", "лампа"))}.
         */
        public Builder edited(String path, UnaryOperator<String> change) {
            edits.merge(path, change, (first, next) -> text -> next.apply(first.apply(text)));
            return this;
        }

        /** Включить профили — слова запуска. */
        public Builder profiles(String... profiles) {
            return property("spring.profiles.active", String.join(",", profiles));
        }

        /** Аргументы командной строки как есть: {@code --hall=big}, {@code лот}. Их видит {@code ApplicationArguments}. */
        public Builder args(String... arguments) {
            this.arguments.addAll(List.of(arguments));
            return this;
        }

        /** Настройка от проверки: сильнее всего остального, в аргументах запуска её не видно. */
        public Builder property(String name, Object value) {
            settings.put(name, String.valueOf(value));
            return this;
        }

        /** Переменная среды: сильнее файла, слабее аргумента. Настоящих переменных приложение не видит. */
        public Builder env(String name, String value) {
            variables.put(name, value);
            return this;
        }

        /** Переменные среды словарём — в том числе из решения. */
        public Builder env(Map<String, String> variables) {
            this.variables.putAll(variables);
            return this;
        }

        /** Умолчания запуска от проверки — слабее любой строки файла, и своего файла {@code @PropertySource} тоже. */
        public Builder defaults(Map<String, ?> defaults) {
            this.defaults.putAll(defaults);
            return this;
        }

        /** Язык сервера: им Boot читает даты и числа. Обычно — русский. */
        public Builder locale(Locale locale) {
            this.locale = locale;
            return this;
        }

        /** Пояс сервера: {@code Asia/Vladivostok}. Обычно — UTC. */
        public Builder zone(String zone) {
            this.zone = zone;
            return this;
        }

        // -------------------------------------------------------------- части приложения

        /** Здоровье: {@link AppTask#health}. */
        public Builder health() { return kit(Kit.HEALTH); }

        /** Разборщик JSON, который делает сам Boot: бин {@code JsonMapper}. */
        public Builder json() { return kit(Kit.JSON); }

        /** Справка о приложении: {@link AppTask#info}. */
        public Builder info() { return kit(Kit.INFO); }

        /** Счётчики: {@link AppTask#meters}. */
        public Builder metrics() { return kit(Kit.METRICS); }

        public Builder kit(Kit kit) {
            autoConfigurations.addAll(kit.names);
            return this;
        }

        /** Автоконфигурации сверх наборов: часть решения или ядра. Порядок и условия решает Boot, а не этот список. */
        public Builder auto(Class<?>... types) {
            for (Class<?> type : types) {
                if (type.getNestHost().getName().endsWith("ClosedTest")) {
                    throw new IllegalArgumentException("Автоконфигурация " + type.getSimpleName()
                            + " — из закрытого теста: Boot ищет её по имени и не найдёт; положите в ядро");
                }
                autoConfigurations.add(type.getName());
            }
            return this;
        }

        /** Автоконфигурация библиотеки — по имени класса. */
        public Builder auto(String className) {
            autoConfigurations.add(className);
            return this;
        }

        /** Библиотеки «нет»: класса с таким именем или из такого пакета приложение не найдёт. */
        public Builder withoutLibrary(String prefix) {
            hidden.add(prefix);
            return this;
        }

        // -------------------------------------------------------------- запуск

        /** Запуск, который настроил ученик. Стены и источники настроек помощник ставит после него. */
        public Builder launch(Consumer<SpringApplicationBuilder> launch) {
            this.launch = launch;
            return this;
        }

        /** Своя запись запуска — когда в неё пишут и объекты проверки. */
        public Builder diary(Diary diary) {
            this.diary = diary;
            return this;
        }

        /** Включить журнал: {@link AppTask#journal}. Одновременно — только у одного приложения. */
        public Builder journal() {
            journal = true;
            return this;
        }

        /** Поднять приложение. Не поднялось — {@link AssertionError} с причиной: её увидит ученик. */
        public AppTask start() {
            try {
                return open();
            } catch (Refused refused) {
                throw new AssertionError("Приложение не поднялось: " + new StartFailure(refused.getCause()).explain(), refused.getCause());
            }
        }

        /** Приложение подняться не должно: почему не поднялось; {@code null} — поднялось (и сразу остановлено). */
        public StartFailure startFailure() {
            try (AppTask started = open()) {
                return null;
            } catch (Refused refused) {
                return new StartFailure(refused.getCause());
            }
        }

        /** Поднимать в своём потоке: запуск ждёт чего-то, а проверка смотрит. */
        public Pending<AppTask> startAside() {
            return Pending.start("запуск", roots.getFirst().getClassLoader(), this::start);
        }

        /** Не поднялось само приложение — в отличие от отказа помощника ({@link AssertionError}). */
        private static final class Refused extends RuntimeException {
            Refused(Throwable cause) { super(cause); }
        }

        private AppTask open() {
            Journal lines = journal ? new Journal() : null;
            ProjectFiles.Resources resources = resources(lines);
            Machine machine = Machine.set(locale, zone, lines);
            try {
                return Walls.inLoader(resources.getClassLoader(), () -> launch(resources, machine, lines));
            } catch (Throwable e) {
                machine.restore();
                throw e;
            }
        }

        private ProjectFiles.Resources resources(Journal lines) {
            ProjectFiles project = ProjectFiles.of(roots.getFirst().getNestHost());
            files.forEach(project::add);
            edits.forEach(project::edit);
            nearby.forEach(project::found);
            types.values().forEach(project::stand);
            hidden.forEach(project::hide);
            project.own(AUTO_CONFIGURATIONS, String.join("\n", autoConfigurations));
            project.journal(lines);
            return project.resources();
        }

        private AppTask launch(ProjectFiles.Resources resources, Machine machine, Journal lines) {
            List<Class<?>> sources = new ArrayList<>();
            // Ученик написал класс запуска сам (@SpringBootApplication, @EnableAutoConfiguration) — его исключения и действуют.
            boolean own = roots.stream().anyMatch(root -> AnnotatedElementUtils.hasAnnotation(root, EnableAutoConfiguration.class));
            sources.add(own ? Plain.class : Auto.class);
            roots.stream().filter(root -> root.getNestHost() != root).forEach(sources::add);

            SpringApplicationBuilder builder = new SpringApplicationBuilder(resources, sources.toArray(Class<?>[]::new));
            launch.accept(builder);
            SpringApplication application = builder.application();
            Map<String, Object> allDefaults = new LinkedHashMap<>(defaults);
            if (!allDefaults.isEmpty()) {
                application.setDefaultProperties(allDefaults);
            }
            prepare(application, resources, environment(settings, variables), diary, beans, types);
            ConfigurableApplicationContext context;
            Thread thread = Thread.currentThread();
            Thread.UncaughtExceptionHandler handler = thread.getUncaughtExceptionHandler();
            try {
                context = application.run(arguments.toArray(String[]::new));
            } catch (AssertionError refusal) {
                throw refusal;
            } catch (Throwable e) {
                AssertionError refusal = Walls.refusalIn(e);
                if (refusal != null) {
                    throw refusal;
                }
                throw new Refused(e);
            } finally {
                // Boot вешает на поток «main» свой обработчик: он завершает процесс с кодом приложения.
                thread.setUncaughtExceptionHandler(handler == thread.getThreadGroup() ? null : handler);
            }
            return new AppTask((GenericApplicationContext) context, machine, diary, lines);
        }
    }

    // ------------------------------------------------------------------ запуск: общее с TestTask

    static final String AUTO_CONFIGURATIONS =
            "META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports";

    /** Класс приложения, когда своего у решения нет: автоконфигурации — по списку проверки. */
    @Configuration(proxyBeanMethods = false)
    @EnableAutoConfiguration
    static class Auto {}

    @Configuration(proxyBeanMethods = false)
    static class Plain {}


    static ConfigurableEnvironment environment(Map<String, Object> settings, Map<String, Object> variables) {
        return environment(new Walls.OwnEnvironment(), settings, variables);
    }

    static ConfigurableEnvironment environment(Walls.OwnEnvironment environment, Map<String, Object> settings, Map<String, Object> variables) {
        settings.forEach((name, value) -> {
            SettingsGuard.checkName("property(…)", name);
            SettingsGuard.checkValue("property(…)", name, value);
        });
        Map<String, Object> own = new LinkedHashMap<>(settings);
        own.put("spring.config.location", "optional:classpath:/");      // настройки — только из файлов проекта, не с диска
        environment.getPropertySources().addFirst(new MapPropertySource(Walls.OWN, own));
        if (!variables.isEmpty()) {
            environment.getPropertySources().addLast(new SystemEnvironmentPropertySource(
                    StandardEnvironment.SYSTEM_ENVIRONMENT_PROPERTY_SOURCE_NAME, Map.copyOf(variables)));
        }
        return environment;
    }

    /** Контейнер приложения — на фабрике бинов без выражений. */
    static final ApplicationContextFactory CONTEXTS =
            type -> new AnnotationConfigApplicationContext(new Walls.LockedBeanFactory());

    /** Меры на {@link SpringApplication}: окружение без машины, стены бинов, сторож настроек, бины проверки. */
    static void prepare(SpringApplication application, ProjectFiles.Resources resources, ConfigurableEnvironment environment,
            Diary diary, Map<String, Object> beans, Map<String, Class<?>> types) {
        application.setResourceLoader(resources);
        application.setEnvironment(environment);
        application.setWebApplicationType(WebApplicationType.NONE);
        application.setBannerMode(Banner.Mode.OFF);
        application.setLogStartupInfo(false);
        application.setRegisterShutdownHook(false);
        application.setHeadless(true);
        application.setApplicationContextFactory(CONTEXTS);
        application.addListeners(new BeforeFiles(), diary.listener());
        List<ApplicationContextInitializer<?>> initializers = new ArrayList<>();
        initializers.add(new Step(Ordered.HIGHEST_PRECEDENCE, context -> {
            SettingsGuard.checkEnvironment(context.getEnvironment(), Walls.OWN);
            Walls.raise(context);
            // Окружение — раньше решения и автоконфигураций: условия «бина нет» обязаны его видеть.
            beans.forEach(context.getBeanFactory()::registerSingleton);
            types.forEach((name, type) -> ((GenericApplicationContext) context).registerBean(name, type));
        }));
        initializers.addAll(application.getInitializers());
        // Инициализатор ученика мог добавить свой источник настроек: сторож читает всё ещё раз, уже после него.
        initializers.add(new Step(Ordered.LOWEST_PRECEDENCE, AppTask::checkSettings));
        application.setInitializers(initializers);
    }

    /** Шаг подготовки на своём месте: Boot расставляет их по порядку, а не так, как их добавили. */
    private record Step(int order, ApplicationContextInitializer<ConfigurableApplicationContext> action)
            implements ApplicationContextInitializer<ConfigurableApplicationContext>, Ordered {
        @Override public int getOrder() { return order; }
        @Override public void initialize(ConfigurableApplicationContext context) { action.initialize(context); }
    }

    /** Сторож аргументов, переменных и умолчаний запуска — раньше, чем Boot начнёт читать файлы. */
    private static final class BeforeFiles implements ApplicationListener<ApplicationEnvironmentPreparedEvent>, Ordered {
        @Override public int getOrder() { return Ordered.HIGHEST_PRECEDENCE; }

        @Override
        public void onApplicationEvent(ApplicationEnvironmentPreparedEvent event) {
            MutablePropertySources sources = event.getEnvironment().getPropertySources();
            var own = sources.remove(Walls.OWN);
            sources.addFirst(own);                              // сильнее аргументов: их Boot поставил выше
            SettingsGuard.checkSources(event.getEnvironment(), Walls.OWN);
        }
    }

    /** Настройки готового окружения: имена и значения всех источников. */
    static void checkSettings(ConfigurableApplicationContext context) {
        SettingsGuard.checkSources(context.getEnvironment(), Walls.OWN);
        SettingsGuard.checkEnvironment(context.getEnvironment(), Walls.OWN);
    }

    /** Общее на всю JVM: язык, пояс и журнал. Поставить на старте, вернуть при остановке. */
    static final class Machine {

        private final Locale locale = Locale.getDefault();
        private final Locale display = Locale.getDefault(Locale.Category.DISPLAY);
        private final Locale format = Locale.getDefault(Locale.Category.FORMAT);
        private final TimeZone zone = TimeZone.getDefault();
        private final Journal journal;
        private boolean restored;

        private Machine(Journal journal) { this.journal = journal; }

        static Machine set(Locale locale, String zone, Journal journal) {
            Machine machine = new Machine(journal);
            TimeZone timeZone = TimeZone.getTimeZone(ZoneId.of(zone));
            if (journal != null) {
                journal.take();
            }
            Locale.setDefault(locale);
            TimeZone.setDefault(timeZone);
            return machine;
        }

        synchronized void restore() {
            if (restored) {
                return;
            }
            restored = true;
            Locale.setDefault(locale);
            Locale.setDefault(Locale.Category.DISPLAY, display);
            Locale.setDefault(Locale.Category.FORMAT, format);
            TimeZone.setDefault(zone);
            if (journal != null) {
                journal.release();
            }
        }
    }

    // ------------------------------------------------------------------ запущенное приложение

    private final Machine machine;
    private final Diary diary;
    private final Journal journal;

    private AppTask(GenericApplicationContext context, Machine machine, Diary diary, Journal journal) {
        super(context, context.getClassLoader());
        this.machine = machine;
        this.diary = diary;
        this.journal = journal;
    }

    /** Значение настройки, как его видит приложение; {@code null} — нет. */
    public String property(String name) { return context.getEnvironment().getProperty(name); }

    /** Включённые профили — по порядку. */
    public List<String> profiles() { return List.of(context.getEnvironment().getActiveProfiles()); }

    /** Что происходило при запуске, по порядку: {@link Diary}. */
    public Diary diary() { return diary; }

    /** Журнал приложения; его включают в сборке — {@link Builder#journal}. */
    public Journal journal() {
        if (journal == null) {
            throw new IllegalStateException("Журнал не включён: AppTask.of(…).journal()");
        }
        return journal;
    }

    /**
     * Здоровье приложения или его части: {@code UP}, {@code DWalls.OWN}, свой ответ; {@code null} — такой части нет. Без пути —
     * всё приложение; путь — часть ({@code "alarm"}) или группа ({@code "readiness"}, {@code "readiness", "cards"}).
     */
    public String health(String... path) {
        HealthDescriptor found = descriptor(path);
        return found == null ? null : found.getStatus().getCode();
    }

    /** Подробности, которые часть сказала о себе. */
    public Map<String, Object> healthDetails(String... path) {
        return descriptor(path) instanceof IndicatedHealthDescriptor part && part.getDetails() != null ? part.getDetails() : Map.of();
    }

    /** Имена частей здоровья — всего приложения или группы. */
    public Set<String> healthParts(String... path) {
        return descriptor(path) instanceof CompositeHealthDescriptor all ? Set.copyOf(all.getComponents().keySet()) : Set.of();
    }

    private HealthDescriptor descriptor(String... path) {
        HealthEndpoint endpoint = bean(HealthEndpoint.class);
        return Walls.inLoader(loader, () -> path.length == 0 ? endpoint.health() : endpoint.healthForPath(path));
    }

    /** Справка о приложении — всё, что рассказали её части. */
    public Map<String, Object> info() {
        return Walls.inLoader(loader, () -> new InfoEndpoint(
                context.getBeanProvider(InfoContributor.class).orderedStream().toList()).info());
    }

    /** Общий реестр счётчиков. */
    public MeterRegistry meters() { return bean(MeterRegistry.class); }

    /** Сколько приложение при остановке ждёт каждую очередь служб. */
    public Duration stopPatience() { return bean(LifecycleProperties.class).getTimeoutPerShutdownPhase(); }

    /** Завершить приложение, как это делает процесс, и вернуть код завершения. */
    public int exitCode() {
        try {
            return Walls.inLoader(loader, () -> SpringApplication.exit(context));
        } finally {
            close();
        }
    }

    /** Обратиться к приложению в своём потоке — когда ответ придёт не сразу. */
    public <T> Pending<T> async(Function<AppTask, T> call) {
        return Pending.start("обращение", loader, () -> call.apply(this));
    }

    @Override
    public void close() {
        try {
            super.close();
        } finally {
            machine.restore();
        }
    }
}
