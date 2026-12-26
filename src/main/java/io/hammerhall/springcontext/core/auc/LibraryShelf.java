package io.hammerhall.springcontext.core.auc;

import org.springframework.boot.test.context.runner.ApplicationContextRunner;

/**
 * Полка с библиотеками дома — для тестов: на ней можно изобразить дом победнее.
 * <p>
 * Класс прячут от приложения: на вопрос «есть ли библиотека» оно отвечает «нет». Код, который зовёт библиотеку без вопроса,
 * здесь её всё-таки найдёт, а в настоящем доме упадёт с {@code NoClassDefFoundError}. Так же устроен
 * {@code FilteredClassLoader} из Spring Boot.
 */
public final class LibraryShelf {

    private LibraryShelf() {
    }

    /** Такой же дом, но без этой библиотеки: приложение ищет её класс и не находит, будто его никто не писал. */
    public static ApplicationContextRunner without(Class<?> library, ApplicationContextRunner house) {
        return house.withClassLoader(new Poorer(Thread.currentThread().getContextClassLoader(), library.getName()));
    }

    /** Загрузчик того же приложения, в котором одного класса нет. */
    private static final class Poorer extends ClassLoader {

        private final String missing;

        private Poorer(ClassLoader house, String missing) {
            super(house);
            this.missing = missing;
        }

        @Override
        protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
            if (name.equals(missing) || name.startsWith(missing + "$")) {
                throw new ClassNotFoundException(name);
            }
            return super.loadClass(name, resolve);
        }
    }
}
