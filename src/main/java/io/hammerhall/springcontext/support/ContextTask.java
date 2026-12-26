package io.hammerhall.springcontext.support;

import java.util.List;
import java.util.function.Supplier;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.GenericApplicationContext;

/**
 * Помощник закрытых тестов кузни контейнера: поднимает приложение из класса решения — конфигурации или компонента — и
 * окружения, которое кладёт проверка. Приложение здесь — контейнер Spring без Boot, веба и сети; приложение на Boot, с
 * настройками и профилями, — {@link AppTask}.
 *
 * <p><b>Окружение.</b> Готовый объект ядра (часы, каталог, журнал) становится синглтоном; класс ядра — бином, который
 * создаст сам контейнер. И то и другое контейнер знает раньше решения: так стоят части приложения, написанные не
 * учеником. Поставщиков ({@code registerBean(…, () -> …)}) нет: лямбда — класс закрытого теста, решение достало бы её
 * из определения бина.
 *
 * <p><b>Изоляция.</b> Код ученика не должен видеть загрузчик закрытых тестов ни через загрузчик потока, ни через
 * контейнер. Старт, остановка и каждое обращение к контейнеру идут с загрузчиком приложения: он знает только решение.
 * Остальные стены — {@link Walls}. Время теста между обращениями закрывает расширение {@code SolutionLoader}: каждый
 * закрытый тест — {@code @ImperativeAllowed @ExtendWith(SolutionLoader.class)}.
 */
public final class ContextTask extends RunningApp {

    static {
        Journal.silence();
    }

    private ContextTask(GenericApplicationContext context, ClassLoader loader) {
        super(context, loader);
    }

    /**
     * Поднять приложение. Не поднялось — {@link AssertionError} с самой глубокой причиной.
     *
     * @param root        класс решения: конфигурация или компонент — он попадает в приложение, как при сканировании
     * @param environment окружение: готовые объекты ядра и классы ядра
     */
    public static ContextTask start(Class<?> root, Object... environment) {
        return startOrExplain(null, root, environment);
    }

    /** Классы проверки, которые найдёт {@code @ComponentScan} решения: см. {@link #nearby}. */
    public record Nearby(List<Class<?>> types) {}

    /**
     * Компоненты проверки, которые «лежат в том же пакете», — передать среди окружения. Сами они в приложение не попадают:
     * их находит поиск по пакету, если решение его включило.
     *
     * <pre>{@code
     * ContextTask.start(StoCode0006.Config.class, ContextTask.nearby(Fourth.class));
     * }</pre>
     */
    public static Nearby nearby(Class<?>... types) { return new Nearby(List.of(types)); }

    /** Поднять дочерний контекст: родитель уже поднят. */
    public static ContextTask startChild(ContextTask parent, Class<?> root, Object... environment) {
        return startOrExplain(parent, root, environment);
    }

    /** Почему приложение не поднялось — самая глубокая причина; {@code null} — поднялось (и сразу остановлено). */
    public static Throwable startFailure(Class<?> root, Object... environment) {
        try (ContextTask ignored = open(null, root, environment)) {
            return null;
        } catch (RuntimeException e) {
            return Walls.rootCause(e);
        }
    }

    private static ContextTask startOrExplain(ContextTask parent, Class<?> root, Object... environment) {
        try {
            return open(parent, root, environment);
        } catch (RuntimeException e) {
            Throwable cause = Walls.rootCause(e);
            throw new AssertionError("Приложение из " + root.getSimpleName() + " не поднялось: "
                    + (cause.getMessage() == null ? cause.getClass().getSimpleName() : cause.getMessage()), e);
        }
    }

    private static ContextTask open(ContextTask parent, Class<?> root, Object... environment) {
        ProjectFiles project = ProjectFiles.none(root.getNestHost());
        for (Object part : environment) {
            if (part instanceof Nearby(List<Class<?>> types)) {
                types.forEach(project::found);
            } else if (part instanceof Class<?> type) {
                project.stand(type);
            }
        }
        ProjectFiles.Resources resources = project.resources();
        ClassLoader loader = resources.getClassLoader();
        Supplier<ContextTask> start = () -> {
            var context = new AnnotationConfigApplicationContext(new Walls.LockedBeanFactory());
            context.setResourceLoader(resources);
            context.setClassLoader(loader);
            context.setEnvironment(new Walls.OwnEnvironment());
            if (parent != null) {
                context.setParent(parent.context);
            }
            Walls.raise(context);
            for (int i = 0; i < environment.length; i++) {
                if (environment[i] instanceof Nearby) {
                    continue;
                }
                if (environment[i] instanceof Class<?> type) {
                    context.registerBean("core" + i + type.getSimpleName(), type);
                } else {
                    context.getBeanFactory().registerSingleton(
                            "core" + i + environment[i].getClass().getSimpleName(), environment[i]);
                }
            }
            context.register(root);
            try {
                context.refresh();
            } catch (RuntimeException e) {
                context.close();
                AssertionError refusal = Walls.refusalIn(e);
                if (refusal != null) {
                    throw refusal;
                }
                throw e;
            }
            return new ContextTask(context, loader);
        };
        return Walls.inLoader(loader, start);
    }
}
