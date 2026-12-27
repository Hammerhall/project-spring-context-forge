package io.hammerhall.springcontext.support;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.springframework.boot.ApplicationContextFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.SpringBootContextLoader;
import org.springframework.boot.test.context.SpringBootTestContextBootstrapper;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.test.annotation.DirtiesContext.HierarchyMode;
import org.springframework.test.context.ContextConfigurationAttributes;
import org.springframework.test.context.ContextLoader;
import org.springframework.test.context.MergedContextConfiguration;
import org.springframework.test.context.TestContextManager;
import org.springframework.test.context.cache.ContextCache;
import org.springframework.test.context.cache.DefaultCacheAwareContextLoaderDelegate;
import org.springframework.test.context.cache.DefaultContextCache;
import org.springframework.test.context.support.DefaultBootstrapContext;
import org.springframework.util.ClassUtils;

/**
 * Задача на тест: тест пишет ученик, а приложение ему даёт проверка — верное и сломанные. Хороший тест на верном зелёный,
 * на каждом сломанном красный.
 *
 * <pre>{@code
 * TestTask.Result good = TestTask.of(AirCode0030.TowerTest.class).app(TowerConfig.class).run();
 * assertTrue(good.passed(), good.summary());
 * TestTask.Result bad = TestTask.of(AirCode0030.TowerTest.class).app(DeafTowerConfig.class).run();
 * assertFalse(bad.passed(), "диспетчерская молчит, а тест зелёный");
 * }</pre>
 *
 * <p>Класс ученика — обычный тест Spring Boot: поля с {@code @Autowired} и {@code @TestBean} заполняются,
 * {@code @ActiveProfiles}, {@code @TestPropertySource}, {@code @SpringBootTest(properties = …)} и
 * {@code @RecordApplicationEvents} действуют. JUnit решению не виден, поэтому тест — каждый открытый метод без результата:
 * без параметров или с одним — {@link ApplicationContextRunner}. Такой запускатель приходит готовым: приложение проверки в
 * нём уже есть, ученику остаются настройки и сверка.
 *
 * <p>Приложение между методами общее, как у Spring; сколько раз его поднимали — {@link Result#starts()}. Стены — те же, что
 * у {@link AppTask}. Метка закрытого теста — {@link TestLibrariesAllowed}: без неё сканер не пропустит AssertJ в решении.
 */
public final class TestTask {

    static {
        Journal.silence();
    }

    private final List<Class<?>> tests;
    private final Set<Class<?>> app = new LinkedHashSet<>();
    private final Map<String, Object> beans = new LinkedHashMap<>();
    private final Map<String, Class<?>> types = new LinkedHashMap<>();
    private final Map<String, String> files = new LinkedHashMap<>();
    private final Set<String> autoConfigurations = new LinkedHashSet<>(AppTask.Kit.BASE.names);

    private TestTask(List<Class<?>> tests) { this.tests = tests; }

    /** Классы тестов ученика: несколько — когда задача о том, что у них общего. */
    public static TestTask of(Class<?>... tests) { return new TestTask(List.of(tests)); }

    /** Приложение под тестом: конфигурации и компоненты — верные или сломанные. */
    public TestTask app(Class<?>... configurations) {
        app.addAll(List.of(configurations));
        return this;
    }

    /** Окружение: готовые объекты и классы ядра, как у {@link AppTask.Builder#with}. */
    public TestTask with(Object... environment) {
        for (Object part : environment) {
            Class<?> type = part instanceof Class<?> c ? c : part.getClass();
            String name = "core" + (beans.size() + types.size()) + type.getSimpleName();
            if (part instanceof Class<?>) {
                types.put(name, type);
            } else {
                beans.put(name, part);
            }
        }
        return this;
    }

    /** Файл проекта от проверки: {@code application.yml} приложения. */
    public TestTask file(String path, String text) {
        files.put(path, text);
        return this;
    }

    /** Автоконфигурации приложения сверх обычных. */
    public TestTask auto(Class<?>... types) {
        for (Class<?> type : types) {
            autoConfigurations.add(type.getName());
        }
        return this;
    }

    /**
     * Лёгкое приложение: из автоконфигураций Boot остаётся одна подстановка {@code ${…}}. Когда проверка поднимает десятки
     * приложений, а задаче хватает своих классов, прогон становится в разы короче.
     */
    public TestTask light() {
        autoConfigurations.removeIf(name -> AppTask.Kit.BASE.names.contains(name) && !name.endsWith(".PropertyPlaceholderAutoConfiguration"));
        return this;
    }

    /**
     * Чем кончился прогон.
     *
     * @param failures метод → ошибка, только упавшие
     * @param tests    сколько тестов в классе
     * @param starts   сколько раз поднимали приложение
     * @param context  приложение теста не поднялось — почему; {@code null} — поднялось
     */
    public record Result(Map<String, Throwable> failures, int tests, int starts, Throwable context) {

        public boolean passed() { return context == null && tests > 0 && failures.isEmpty(); }

        /** Одной строкой — для сообщения проверки. */
        public String summary() {
            if (context != null) {
                return "приложение теста не поднялось: " + new StartFailure(context).explain();
            }
            if (tests == 0) {
                return "в классе теста нет ни одного открытого метода void без параметров";
            }
            return failures.isEmpty() ? "все тесты прошли" : String.join("\n", failures.entrySet().stream()
                    .map(e -> e.getKey() + ": " + SettingsGuard.firstLines(String.valueOf(e.getValue().getMessage()), 6)).toList());
        }
    }

    /**
     * Классы задачи — заново на каждый прогон. Проверка прогоняет один и тот же тест на нескольких приложениях, а
     * статические поля живут, пока жив класс: запись, которую ученик завёл {@code static} и не чистил, помнила бы прошлое
     * приложение, и верный тест краснел бы. В обычной сборке такой тест прогоняют один раз, и он верен.
     */
    private static final class Fresh extends ClassLoader {

        private final String task;

        private Fresh(Class<?> task) {
            super("test-run", task.getClassLoader());
            this.task = task.getName();
        }

        static List<Class<?>> of(List<Class<?>> tests) {
            Fresh loader = new Fresh(tests.getFirst().getNestHost());
            List<Class<?>> fresh = new ArrayList<>();
            for (Class<?> test : tests) {
                try {
                    fresh.add(loader.loadClass(test.getName()));
                } catch (ClassNotFoundException e) {
                    throw new IllegalStateException("Класс теста " + test.getName() + " не загрузить заново", e);
                }
            }
            return fresh;
        }

        @Override
        protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
            if (!name.equals(task) && !name.startsWith(task + "$")) {
                return super.loadClass(name, resolve);
            }
            synchronized (getClassLoadingLock(name)) {
                Class<?> loaded = findLoadedClass(name);
                return loaded != null ? loaded : define(name);
            }
        }

        private Class<?> define(String name) throws ClassNotFoundException {
            try (InputStream file = getResourceAsStream(name.replace('.', '/') + ".class")) {
                if (file == null) {
                    throw new ClassNotFoundException(name);
                }
                byte[] bytes = file.readAllBytes();
                return defineClass(name, bytes, 0, bytes.length);
            } catch (IOException e) {
                throw new ClassNotFoundException(name, e);
            }
        }
    }

    /** Прогнать все тесты; приложения и статические поля — свои у каждого прогона, между прогонами ничего общего. */
    public Result run() { return onMachine(() -> go(false)); }

    /** Прогнать до первого красного: про сломанное приложение остальные тесты уже ничего не добавят. */
    public Result runUntilRed() { return onMachine(() -> go(true)); }

    /**
     * Прогнать несколько тестов разом, каждый в своём потоке: когда тест ученика ждёт, ждут они вместе, а не по очереди.
     * Ответы — в том же порядке.
     */
    public static List<Result> together(TestTask... tasks) {
        return onMachine(() -> {
            List<FutureTask<Result>> runs = Stream.of(tasks).map(task -> new FutureTask<>(() -> task.go(false))).toList();
            runs.forEach(run -> {
                Thread thread = new Thread(run, "test-run");
                thread.setDaemon(true);
                thread.setContextClassLoader(Thread.currentThread().getContextClassLoader());
                thread.start();
            });
            return runs.stream().map(TestTask::result).toList();
        });
    }

    private static Result result(FutureTask<Result> run) {
        try {
            return run.get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new AssertionError("Проверку прервали");
        } catch (ExecutionException e) {
            if (e.getCause() instanceof Error error) {
                throw error;
            }
            throw e.getCause() instanceof RuntimeException unchecked ? unchecked : new IllegalStateException(e.getCause());
        }
    }

    /** Язык и пояс — общие на всю машину: их ставят один раз на всех, кто идёт разом. */
    private static <T> T onMachine(Supplier<T> action) {
        AppTask.Machine machine = AppTask.Machine.set(Locale.of("ru", "RU"), "UTC", null);
        try {
            return action.get();
        } finally {
            machine.restore();
        }
    }

    private Result go(boolean untilRed) {
        Class<?> task = tests.getFirst().getNestHost();
        // Приложение вложено в тот же класс, что и тест (так — в тестах самого помощника): классы у них общие.
        boolean apart = app.stream().noneMatch(type -> type.getNestHost() == task);
        List<Class<?>> fresh = apart ? Fresh.of(tests) : tests;
        ProjectFiles project = ProjectFiles.of(fresh.getFirst().getNestHost());
        files.forEach(project::add);
        app.forEach(project::stand);
        types.values().forEach(project::stand);
        project.own(AppTask.AUTO_CONFIGURATIONS, String.join("\n", autoConfigurations));
        ProjectFiles.Resources resources = project.resources();
        return Walls.inLoader(resources.getClassLoader(), () -> new Run(fresh, resources, untilRed).go());
    }

    /** Один прогон: свой кеш приложений и свой счёт подъёмов. */
    private final class Run {

        private final List<Class<?>> tests;
        private final ProjectFiles.Resources resources;
        private final ContextCache cache = new DefaultContextCache();
        private final AtomicInteger starts = new AtomicInteger();
        private final boolean untilRed;

        private Run(List<Class<?>> tests, ProjectFiles.Resources resources, boolean untilRed) {
            this.tests = tests;
            this.resources = resources;
            this.untilRed = untilRed;
        }

        Result go() {
            Map<String, Throwable> failures = new LinkedHashMap<>();
            List<TestContextManager> managers = new ArrayList<>();
            int count = 0;
            try {
                for (Class<?> test : tests) {
                    List<Method> methods = methods(test);
                    count += methods.size();
                    if (methods.isEmpty()) {
                        continue;
                    }
                    TestContextManager manager = manager(test);
                    managers.add(manager);
                    manager.beforeTestClass();
                    for (Method method : methods) {
                        Object instance = instance(test);
                        // Тест с запускателем поднимает приложение сам: общее ему не нужно и могло бы не подняться.
                        boolean plain = method.getParameterCount() == 1;
                        if (!plain) {
                            try {
                                manager.prepareTestInstance(instance);
                            } catch (Exception | LinkageError e) {
                                AssertionError refusal = Walls.refusalIn(e);
                                if (refusal != null) {
                                    throw refusal;
                                }
                                return new Result(Map.of(), count, starts.get(), startError(e));
                            }
                            manager.beforeTestMethod(instance, method);
                        }
                        Throwable thrown = call(instance, method, plain ? new Object[] {runner()} : new Object[0]);
                        if (thrown != null) {
                            failures.put((tests.size() == 1 ? "" : test.getSimpleName() + ".") + method.getName(), thrown);
                        }
                        if (!plain) {
                            manager.afterTestMethod(instance, method, thrown);
                        }
                        if (untilRed && thrown != null) {
                            return new Result(failures, count, starts.get(), null);
                        }
                    }
                    manager.afterTestClass();
                }
                return new Result(failures, count, starts.get(), null);
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e) {
                throw new IllegalStateException(e);
            } finally {
                for (TestContextManager manager : managers) {
                    if (manager.getTestContext().hasApplicationContext()) {
                        manager.getTestContext().markApplicationContextDirty(HierarchyMode.EXHAUSTIVE);
                    }
                }
            }
        }

        /** Spring Test оборачивает ошибку запуска своей; причина — под ней. */
        private static Throwable startError(Throwable e) {
            return e instanceof IllegalStateException && e.getCause() != null ? e.getCause() : e;
        }

        private static List<Method> methods(Class<?> test) {
            return Arrays.stream(test.getMethods())
                    .filter(m -> m.getDeclaringClass() != Object.class && !Modifier.isStatic(m.getModifiers())
                            && m.getReturnType() == void.class
                            && (m.getParameterCount() == 0
                                    || m.getParameterCount() == 1 && m.getParameterTypes()[0] == ApplicationContextRunner.class))
                    .sorted(Comparator.comparing(Method::getName)).toList();
        }

        private static Object instance(Class<?> test) {
            try {
                Constructor<?> constructor = test.getDeclaredConstructor();
                constructor.setAccessible(true);
                return constructor.newInstance();
            } catch (ReflectiveOperationException e) {
                throw new AssertionError("Класс " + test.getSimpleName() + " не создать: нужен конструктор без параметров.", e);
            }
        }

        private static Throwable call(Object instance, Method method, Object... arguments) throws IllegalAccessException {
            try {
                method.setAccessible(true);
                method.invoke(instance, arguments);
                return null;
            } catch (InvocationTargetException e) {
                return e.getCause();
            }
        }

        private TestContextManager manager(Class<?> test) {
            Bootstrapper bootstrapper = new Bootstrapper(this);
            bootstrapper.setBootstrapContext(new DefaultBootstrapContext(test, new DefaultCacheAwareContextLoaderDelegate(cache)));
            return new TestContextManager(bootstrapper);
        }

        Set<Class<?>> app() { return app; }

        SpringApplication application() {
            starts.incrementAndGet();
            SpringApplication application = new SpringApplication(resources, AppTask.Auto.class);
            AppTask.prepare(application, resources, AppTask.environment(Map.of(), Map.of()), new Diary(), beans, types);
            return application;
        }

        private ApplicationContextRunner runner() {
            ClassLoader loader = resources.getClassLoader();
            Class<?>[] auto = autoConfigurations.stream().map(name -> ClassUtils.resolveClassName(name, loader)).toArray(Class<?>[]::new);
            return new ApplicationContextRunner(() -> {
                starts.incrementAndGet();
                var context = new AnnotationConfigApplicationContext(new Walls.LockedBeanFactory());
                context.setResourceLoader(resources);
                context.setEnvironment(AppTask.environment(new Walls.RunnerEnvironment(), Map.of(), Map.of()));
                Walls.raise(context);
                beans.forEach(context.getBeanFactory()::registerSingleton);
                types.forEach((name, type) -> context.registerBean(name, type));
                return context;
            }).withClassLoader(loader).withInitializer(AppTask::checkSettings)
                    .withConfiguration(AutoConfigurations.of(auto)).withUserConfiguration(app.toArray(Class<?>[]::new));
        }
    }

    /** Как у {@code @SpringBootTest}, но приложение не ищется по пакетам: его даёт проверка. */
    private static final class Bootstrapper extends SpringBootTestContextBootstrapper {

        private final Run run;

        private Bootstrapper(Run run) { this.run = run; }

        @Override
        protected Class<?>[] getOrFindConfigurationClasses(MergedContextConfiguration config) {
            Set<Class<?>> all = new LinkedHashSet<>(run.app());
            for (Class<?> type : config.getClasses()) {
                if (!AnnotatedElementUtils.hasAnnotation(type, TestConfiguration.class)) {
                    throw new AssertionError("Приложение для теста даёт проверка: уберите " + type.getSimpleName()
                            + " из classes и вложенную @Configuration — своё для теста помечают @TestConfiguration или @TestBean.");
                }
                all.add(type);
            }
            return all.toArray(Class<?>[]::new);
        }

        @Override
        protected ContextLoader resolveContextLoader(Class<?> testClass, List<ContextConfigurationAttributes> attributes) {
            super.resolveContextLoader(testClass, attributes);      // классы из @SpringBootTest(classes = …) — их увидит проверка выше
            return new Loader(run);
        }
    }

    private static final class Loader extends SpringBootContextLoader {

        private final Run run;

        private Loader(Run run) { this.run = run; }

        @Override protected SpringApplication getSpringApplication() { return run.application(); }
        @Override protected ConfigurableEnvironment getEnvironment() { return AppTask.environment(Map.of(), Map.of()); }

        @Override
        protected ApplicationContextFactory getApplicationContextFactory(MergedContextConfiguration config) {
            return AppTask.CONTEXTS;
        }
    }
}
