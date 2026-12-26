package io.hammerhall.springcontext.support;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.support.GenericApplicationContext;

/**
 * Поднятое приложение проверки — то, что одинаково у контейнера без Boot ({@link ContextTask}) и приложения Boot
 * ({@link AppTask}): достать бин, пересчитать, спросить, кто его объявил, разослать сообщение, остановить. Каждое
 * обращение идёт с загрузчиком потока приложения.
 */
public abstract sealed class RunningApp implements AutoCloseable permits ContextTask, AppTask {

    final GenericApplicationContext context;
    final ClassLoader loader;

    RunningApp(GenericApplicationContext context, ClassLoader loader) {
        this.context = context;
        this.loader = loader;
    }

    /** Бин этого типа — ровно один; иначе {@link AssertionError}, какие нашлись. */
    public <T> T bean(Class<T> type) {
        return Walls.inLoader(loader, () -> context.getBean(only(type), type));
    }

    /** Бин с этим именем или псевдонимом; нет такого — {@link AssertionError}. */
    public <T> T bean(String name, Class<T> type) {
        return Walls.inLoader(loader, () -> {
            if (!context.containsBean(name)) {
                throw new AssertionError("В приложении нет бина с именем " + name);
            }
            Object bean = context.getBean(name);
            if (!type.isInstance(bean)) {
                throw new AssertionError("Бин " + name + " — " + bean.getClass().getSimpleName() + ", а нужен "
                        + type.getSimpleName());
            }
            return type.cast(bean);
        });
    }

    /** Имена бинов этого типа — только своих, без родительских. */
    public List<String> names(Class<?> type) {
        return Walls.inLoader(loader, () -> List.of(context.getBeanNamesForType(type)));
    }

    /** Сколько бинов этого типа — своих, без родительских. */
    public int count(Class<?> type) {
        return names(type).size();
    }

    /** Есть ли бин этого типа. */
    public boolean has(Class<?> type) {
        return count(type) > 0;
    }

    /** Все бины этого типа: имя → объект. */
    public <T> Map<String, T> beans(Class<T> type) {
        return Walls.inLoader(loader, () -> Map.copyOf(context.getBeansOfType(type)));
    }

    /**
     * Метод {@code @Bean}, который создал бин этого типа; {@code null} — бин создан из класса, без такого метода.
     * Бин окружения сюда не передают: у готового объекта описания нет.
     */
    public String factoryMethod(Class<?> type) {
        return definition(type).getFactoryMethodName();
    }

    /** Имя конфигурации, в которой объявлен бин этого типа; {@code null} — бин создан из класса. */
    public String declaredIn(Class<?> type) {
        return definition(type).getFactoryBeanName();
    }

    /** Разослать сообщение по приложению — его услышат слушатели решения. */
    public void publish(Object event) {
        Walls.inLoader(loader, () -> {
            context.publishEvent(event);
            return null;
        });
    }

    /** Начать остановку в своём потоке: приложение прощается, а проверка смотрит. */
    public Pending<Void> beginStop() {
        return Pending.start("остановка", loader, () -> {
            close();
            return null;
        });
    }

    @Override
    public void close() {
        Walls.inLoader(loader, () -> {
            context.close();
            return null;
        });
    }

    private String only(Class<?> type) {
        List<String> names = names(type);
        if (names.size() != 1) {
            throw new AssertionError("Бин " + type.getSimpleName() + " должен быть ровно один, а в приложении их "
                    + names.size() + (names.isEmpty() ? "" : ": " + String.join(", ", names)));
        }
        return names.getFirst();
    }

    private BeanDefinition definition(Class<?> type) {
        return context.getBeanFactory().getBeanDefinition(only(type));
    }
}
