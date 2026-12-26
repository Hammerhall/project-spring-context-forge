package io.hammerhall.springcontext.support;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import java.util.regex.Pattern;
import org.springframework.core.io.DefaultResourceLoader;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;

/**
 * Файлы проекта, которые решение написало строками ({@link ResourceFile}), — в памяти, без диска: файловая система
 * проверки только для чтения. Приложение видит их через загрузчик классов, как обычные файлы из
 * {@code src/main/resources}: настройки и тексты сообщений.
 */
final class ProjectFiles {

    private static final Pattern SETTINGS = Pattern.compile("application(-[\\w.-]+)?\\.(yml|yaml|properties)");
    private static final Pattern TEXTS = Pattern.compile("[a-z][a-z0-9-]*(_[a-z]{2}(_[A-Z]{2})?)?\\.properties");

    private final Class<?> task;
    private final Map<String, byte[]> files = new LinkedHashMap<>();
    private final Map<String, Class<?>> found = new LinkedHashMap<>();
    private final List<Class<?>> nearby = new ArrayList<>();
    private final Map<String, ClassLoader> stands = new LinkedHashMap<>();
    private final List<String> hidden = new ArrayList<>();
    private Journal journal;

    private ProjectFiles(Class<?> task) { this.task = task; }

    /** Собрать файлы задачи: строки с {@link ResourceFile} в самом классе задачи и во вложенных. */
    static ProjectFiles of(Class<?> task) {
        ProjectFiles files = new ProjectFiles(task);
        files.collect(task);
        return files;
    }

    /** Без файлов: приложению без Boot настройки не нужны, а поиск классов — в тех же границах. */
    static ProjectFiles none(Class<?> task) { return new ProjectFiles(task); }

    private void collect(Class<?> type) {
        for (Field field : type.getDeclaredFields()) {
            ResourceFile file = field.getAnnotation(ResourceFile.class);
            if (file == null) {
                continue;
            }
            if (!Modifier.isStatic(field.getModifiers()) || field.getType() != String.class) {
                throw SettingsGuard.refusal(file.value(), "поле " + field.getName() + " должно быть static String");
            }
            try {
                field.setAccessible(true);
                add(file.value(), (String) field.get(null));
            } catch (IllegalAccessException e) {
                throw new IllegalStateException(e);
            }
        }
        for (Class<?> nested : type.getDeclaredClasses()) {
            collect(nested);
        }
    }

    void add(String path, String text) {
        boolean settings = SETTINGS.matcher(path).matches();
        if (!settings && !TEXTS.matcher(path).matches()) {
            throw SettingsGuard.refusal(path, "такого файла в проверке нет: можно application.yml, application-<профиль>.yml"
                    + " и свои .properties без папок");
        }
        if (text == null) {
            throw SettingsGuard.refusal(path, "текст файла — null");
        }
        if (files.putIfAbsent(path, text.getBytes(StandardCharsets.UTF_8)) != null) {
            throw SettingsGuard.refusal(path, "файл описан дважды");
        }
        if (settings || !path.startsWith("messages")) {
            SettingsGuard.checkFile(path, text);               // hall.properties подключает @PropertySource — это тоже настройки
        }
    }

    /** Файл уже есть, и в нём меняют текст. Проверяют его после этого так же строго, как и новый. */
    void edit(String path, UnaryOperator<String> change) {
        byte[] was = files.remove(path);
        if (was == null) {
            throw SettingsGuard.refusal(path, "такого файла в решении нет: менять нечего");
        }
        add(path, change.apply(new String(was, StandardCharsets.UTF_8)));
    }

    /** Файл, который кладёт сам помощник: перечень автоконфигураций. */
    void own(String path, String text) { files.put(path, text.getBytes(StandardCharsets.UTF_8)); }

    /** Класс проверки, который найдёт {@code @ComponentScan} решения, как если бы он лежал в том же пакете. */
    void found(Class<?> type) {
        for (Class<?> c = type; c != null && c.getNestHost() == type.getNestHost(); c = c.getSuperclass()) {
            found.put(c.getName(), c);
            files.put(ClassOutline.path(c), ClassOutline.of(c));
        }
        nearby.add(type);
        stand(type);
    }

    /**
     * Класс проверки, бин которого создаст контейнер. Он живёт в загрузчике закрытых тестов, и обёртку
     * вокруг него ({@code @Async}, {@code @Retryable}, {@code @Aspect}) Spring кладёт туда же, а ищет — здесь.
     */
    void stand(Class<?> type) { stands.put(type.getNestHost().getName(), type.getClassLoader()); }

    /** Библиотека, которой «нет»: класс с таким именем или из такого пакета приложение не найдёт. */
    void hide(String prefix) { hidden.add(prefix); }

    void journal(Journal journal) { this.journal = journal; }

    Resources resources() { return new Resources(new Loader(this), this); }

    /**
     * Загрузчик приложения: классы — у загрузчика решения, сверх них — файлы проекта. О закрытых тестах он не знает, как
     * и загрузчик решения; исключения — классы, которые проверка сама назвала «лежат рядом», и обёртки вокруг её бинов.
     */
    static final class Loader extends ClassLoader {

        private final Map<String, byte[]> files;
        private final Map<String, Class<?>> found;
        private final Map<String, ClassLoader> stands;
        private final List<String> hidden;
        final Journal journal;

        private Loader(ProjectFiles project) {
            super("application", project.task.getClassLoader());
            this.files = Map.copyOf(project.files);
            this.found = Map.copyOf(project.found);
            this.stands = Map.copyOf(project.stands);
            this.hidden = List.copyOf(project.hidden);
            this.journal = project.journal;
        }

        @Override
        protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
            if (hidden.stream().anyMatch(name::startsWith)) {
                throw new ClassNotFoundException(name);
            }
            Class<?> own = found.get(name);
            if (own != null) {
                return own;
            }
            int wrapper = name.indexOf("$$SpringCGLIB$$");
            ClassLoader stand = wrapper < 0 ? null : stands.get(name.substring(0, name.indexOf('$')));
            return stand != null ? stand.loadClass(name) : super.loadClass(name, resolve);
        }

        @Override
        public URL getResource(String name) {
            URL own = own(name);
            return own != null ? own : super.getResource(name);
        }

        @Override
        public Enumeration<URL> getResources(String name) throws IOException {
            URL own = own(name);
            return own != null ? Collections.enumeration(Collections.singleton(own)) : super.getResources(name);
        }

        @Override
        public InputStream getResourceAsStream(String name) {
            byte[] bytes = files.get(name);
            return bytes != null ? new ByteArrayInputStream(bytes) : super.getResourceAsStream(name);
        }

        private URL own(String name) {
            byte[] bytes = files.get(name);
            if (bytes == null) {
                return null;
            }
            try {
                return URL.of(URI.create("project:/" + name), new InMemory(bytes));
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }
    }

    private static final class InMemory extends URLStreamHandler {

        private final byte[] bytes;

        private InMemory(byte[] bytes) { this.bytes = bytes; }

        @Override
        protected URLConnection openConnection(URL url) {
            return new URLConnection(url) {
                @Override public void connect() {}
                @Override public InputStream getInputStream() { return new ByteArrayInputStream(bytes); }
                @Override public long getContentLengthLong() { return bytes.length; }
                @Override public int getContentLength() { return bytes.length; }
            };
        }
    }

    /**
     * Ресурсы приложения: только из загрузчика. Адрес с любой другой схемой — отказ, откуда бы он ни пришёл.
     *
     * <p>Поиск классов ({@code @ComponentScan}, {@code @ConfigurationPropertiesScan}) находит вложенные классы своей
     * задачи и классы ядра. Соседние задачи того же пакета в приложение не попадают, даже если
     * лежат в проекте: иначе приложение собиралось бы у каждого по-своему.
     */
    static final class Resources extends DefaultResourceLoader implements ResourcePatternResolver {

        private static final Pattern SCHEME = Pattern.compile("^\\s*[a-zA-Z][a-zA-Z0-9+.*-]*:.*", Pattern.DOTALL);

        private final PathMatchingResourcePatternResolver patterns = new PathMatchingResourcePatternResolver(this);
        private final String task;
        private final String core;
        private final List<Class<?>> nearby;

        private Resources(ClassLoader loader, ProjectFiles project) {
            super(loader);
            this.task = project.task.getName().replace('.', '/');
            this.core = Walls.class.getPackageName().replace('.', '/').replaceFirst("/support$", "/core/");
            this.nearby = List.copyOf(project.nearby);
        }

        @Override
        public Resource getResource(String location) {
            if (SCHEME.matcher(location).matches() && !location.startsWith(CLASSPATH_URL_PREFIX)) {
                throw new IllegalArgumentException("Ресурс по адресу в проверке закрыт: " + location);
            }
            return super.getResource(location);
        }

        @Override
        public Resource[] getResources(String pattern) throws IOException {
            if (!pattern.startsWith(CLASSPATH_ALL_URL_PREFIX) || !pattern.endsWith(".class")) {
                return new Resource[] {getResource(pattern)};
            }
            List<Resource> classes = new ArrayList<>();
            for (Resource resource : patterns.getResources(pattern)) {
                String path = resource.getURL().getPath();
                if (path.contains("/" + task + "$") || path.endsWith("/" + task + ".class") || path.contains("/" + core)
                        || path.contains("!/" + core)) {
                    classes.add(resource);
                }
            }
            int from = CLASSPATH_ALL_URL_PREFIX.length();
            String base = pattern.substring(from, pattern.indexOf('*', from)).replaceFirst("^/", "");
            if (task.startsWith(base)) {
                for (Class<?> type : nearby) {
                    classes.add(getResource(CLASSPATH_URL_PREFIX + ClassOutline.path(type)));
                }
            }
            return classes.toArray(Resource[]::new);
        }
    }
}
