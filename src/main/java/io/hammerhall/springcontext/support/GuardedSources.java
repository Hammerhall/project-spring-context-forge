package io.hammerhall.springcontext.support;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import org.springframework.boot.context.properties.source.ConfigurationPropertyName;
import org.springframework.boot.context.properties.source.ConfigurationPropertySources;
import org.springframework.boot.env.PropertySourceInfo;
import org.springframework.boot.origin.Origin;
import org.springframework.boot.origin.OriginLookup;
import org.springframework.core.env.CompositePropertySource;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.EnumerablePropertySource;
import org.springframework.core.env.MapPropertySource;
import org.springframework.core.env.MutablePropertySources;
import org.springframework.core.env.PropertySource;
import org.springframework.core.env.SystemEnvironmentPropertySource;
import org.springframework.util.StringUtils;

/**
 * Источники настроек приложения проверки. Каждый, кто бы его ни добавил и когда бы ни добавил, встаёт под присмотр:
 * сторож ({@link SettingsGuard}) смотрит на строку <b>в тот миг, когда её читают</b>, и отдаёт дальше ровно то, что
 * посмотрел.
 *
 * <p>Проверить источник один раз мало. Свой источник ученика — это код: он волен ответить при проверке одно, а Boot —
 * другое; не назвать своих имён вовсе; подмениться после проверки; поменять словарь, на котором стоит. Поэтому стена
 * здесь, на чтении, а обход до запуска ({@link SettingsGuard#checkSources}) — только чтобы отказать пораньше.
 *
 * <p>Живой источник остаётся живым: строка читается заново каждый раз. По имени ({@link #get}) отдают сам источник, а не
 * присмотр за ним: код, который ищет в списке свой объект, его находит.
 */
final class GuardedSources extends MutablePropertySources {

    private static final String BOOT_VIEW =
            "org.springframework.boot.context.properties.source.ConfigurationPropertySourcesPropertySource";

    private ConfigurableEnvironment environment;
    private Own own;
    private volatile Thread attaching;

    /** Чьи это источники. Окружение знает себя только после своего конструктора. */
    void belongTo(ConfigurableEnvironment environment) { this.environment = environment; }

    /**
     * Источник самого помощника — самый сильный; его строки сторож не проверяет. Узнаётся по самому объекту, а не по имени:
     * назвать свой источник так же может каждый. Менять его словарь нельзя.
     */
    static final class Own extends MapPropertySource {
        Own(Map<String, Object> settings) {
            super(Walls.OWN, Collections.unmodifiableMap(new LinkedHashMap<>(settings)));
        }
    }

    /** Поставить источник помощника первым — тот самый, какой был вначале. */
    void ownFirst() {
        if (own != null) {
            remove(Walls.OWN);
            super.addFirst(own);
        }
    }

    private Object ownValue(String property) { return own == null ? null : own.getProperty(property); }

    // ------------------------------------------------------------------ добавляют — под присмотр

    @Override
    public void addFirst(PropertySource<?> source) {
        if (!attached(source)) {
            super.addFirst(watched(source));
        }
    }

    @Override
    public void addLast(PropertySource<?> source) {
        if (!attached(source)) {
            super.addLast(watched(source));
        }
    }

    @Override
    public void addBefore(String relative, PropertySource<?> source) {
        if (!attached(source)) {
            super.addBefore(relative, watched(source));
        }
    }

    @Override
    public void addAfter(String relative, PropertySource<?> source) {
        if (!attached(source)) {
            super.addAfter(relative, watched(source));
        }
    }

    @Override
    public void replace(String name, PropertySource<?> source) {
        if (!attached(source)) {
            super.replace(name, watched(source));
        }
    }

    /** Источник, который добавили, — сам, без присмотра: настройки приложения через него никто не читает. */
    @Override
    public PropertySource<?> get(String name) {
        PropertySource<?> found = super.get(name);
        return found instanceof Watched watched ? watched.look().source() : found;
    }

    /**
     * Свод всех источников, через который Boot читает имена свободной записью. Чей бы свод ни принесли, встаёт свой:
     * чужой читал бы источники другого окружения мимо присмотра.
     */
    private boolean attached(PropertySource<?> source) {
        if (!view(source) || attaching == Thread.currentThread()) {
            return false;
        }
        synchronized (this) {
            attaching = Thread.currentThread();
            try {
                ConfigurationPropertySources.attach(environment);
            } finally {
                attaching = null;
            }
        }
        return true;
    }

    private static boolean view(PropertySource<?> source) { return source.getClass().getName().equals(BOOT_VIEW); }

    @SuppressWarnings("unchecked")
    private PropertySource<?> watched(PropertySource<?> source) {
        if (source instanceof Own ours && (own == null || own == ours)) {
            own = ours;
            return ours;
        }
        // StubPropertySource — пустое место: строк у него нет. Наследник — уже код ученика.
        if (source instanceof Watched || view(source) || source.getClass() == PropertySource.StubPropertySource.class) {
            return source;
        }
        Object inside = source.getSource();                  // один раз: это метод, и ответить он может по-разному
        if (inside instanceof ConfigurableEnvironment) {
            throw SettingsGuard.refusal("Источник «" + source.getName() + "»",
                    "внутри него другое окружение, а Boot читал бы его настройки напрямую; отдавайте строки сами");
        }
        Look look = Look.of(source, this::ownValue);
        return switch (source) {
            case SystemEnvironmentPropertySource variables -> new Variables(variables, (Map<String, Object>) inside, look);
            case MapPropertySource map -> new Lines(map, (Map<String, Object>) inside, look);
            case CompositePropertySource parts -> new Parts(parts, look);
            case EnumerablePropertySource<?> list -> new Listed(list, inside, look);
            default -> new Silent(source, inside, look);
        };
    }

    // ------------------------------------------------------------------ присмотр

    /** Источник под присмотром. */
    interface Watched extends OriginLookup<String>, PropertySourceInfo {

        Look look();

        @Override default Origin getOrigin(String name) { return OriginLookup.getOrigin(look().source, name); }

        @Override
        default boolean isImmutable() { return look().source instanceof PropertySourceInfo known && known.isImmutable(); }

        @Override default String getPrefix() { return look().prefix; }
    }

    /**
     * Прочесть строку у источника, посмотреть на неё и отдать то, что посмотрели.
     *
     * @param prefix приставка переменных, какой её назвал источник, когда его добавили; {@code null} — нет
     * @param own    строка помощника с таким именем
     */
    record Look(PropertySource<?> source, String prefix, Function<String, Object> own) {

        static Look of(PropertySource<?> source, Function<String, Object> own) {
            String prefix = source instanceof PropertySourceInfo known ? known.getPrefix() : null;
            return new Look(source, StringUtils.hasText(prefix) ? prefix : null, own);
        }

        Object at(String name) { return seen(name, source.getProperty(name)); }

        Object seen(String name, Object value) {
            return SettingsGuard.checkLine(source instanceof SystemEnvironmentPropertySource ? "Переменная " + name : "Запуск приложения",
                    name, prefix == null ? null : ConfigurationPropertyName.adapt(prefix, '.'), value, own.apply(name));
        }
    }

    private static final class Lines extends MapPropertySource implements Watched {

        private final MapPropertySource lines;
        private final Look look;

        private Lines(MapPropertySource lines, Map<String, Object> inside, Look look) {
            super(lines.getName(), inside);
            this.lines = lines;
            this.look = look;
        }

        @Override public Look look() { return look; }
        @Override public Object getProperty(String name) { return look.at(name); }
        @Override public boolean containsProperty(String name) { return lines.containsProperty(name); }
        @Override public String[] getPropertyNames() { return lines.getPropertyNames(); }
    }

    private static final class Variables extends SystemEnvironmentPropertySource implements Watched {

        private final SystemEnvironmentPropertySource variables;
        private final Look look;

        private Variables(SystemEnvironmentPropertySource variables, Map<String, Object> inside, Look look) {
            super(variables.getName(), new Seen(inside, look));
            this.variables = variables;
            this.look = look;
        }

        @Override public Look look() { return look; }
        @Override public Object getProperty(String name) { return look.at(name); }
        @Override public boolean containsProperty(String name) { return variables.containsProperty(name); }
        @Override public String[] getPropertyNames() { return variables.getPropertyNames(); }
    }

    /** Словарь переменных среды: Boot читает его напрямую, мимо источника, поэтому присмотр и здесь. */
    private static final class Seen extends AbstractMap<String, Object> {

        private final Map<String, Object> lines;
        private final Look look;

        private Seen(Map<String, Object> lines, Look look) {
            this.lines = lines;
            this.look = look;
        }

        @Override public int size() { return lines.size(); }
        @Override public boolean containsKey(Object name) { return lines.containsKey(name); }
        @Override public Object get(Object name) { return look.seen(String.valueOf(name), lines.get(name)); }
        @Override public Object put(String name, Object value) { return lines.put(name, value); }
        @Override public Object remove(Object name) { return lines.remove(name); }

        @Override
        public Set<Entry<String, Object>> entrySet() {
            Set<Entry<String, Object>> seen = new LinkedHashSet<>();
            lines.forEach((name, value) -> seen.add(new SimpleImmutableEntry<>(name, look.seen(name, value))));
            return Collections.unmodifiableSet(seen);
        }
    }

    private static final class Parts extends CompositePropertySource implements Watched {

        private final CompositePropertySource parts;
        private final Look look;

        private Parts(CompositePropertySource parts, Look look) {
            super(parts.getName());
            this.parts = parts;
            this.look = look;
        }

        @Override public Look look() { return look; }
        @Override public Object getProperty(String name) { return look.at(name); }
        @Override public boolean containsProperty(String name) { return parts.containsProperty(name); }
        @Override public String[] getPropertyNames() { return parts.getPropertyNames(); }
        @Override public void addPropertySource(PropertySource<?> part) { parts.addPropertySource(part); }
        @Override public void addFirstPropertySource(PropertySource<?> part) { parts.addFirstPropertySource(part); }
        @Override public Collection<PropertySource<?>> getPropertySources() { return parts.getPropertySources(); }
    }

    private static final class Listed extends EnumerablePropertySource<Object> implements Watched {

        private final EnumerablePropertySource<?> list;
        private final Look look;

        private Listed(EnumerablePropertySource<?> list, Object inside, Look look) {
            super(list.getName(), inside);
            this.list = list;
            this.look = look;
        }

        @Override public Look look() { return look; }
        @Override public Object getProperty(String name) { return look.at(name); }
        @Override public boolean containsProperty(String name) { return list.containsProperty(name); }
        @Override public String[] getPropertyNames() { return list.getPropertyNames(); }
    }

    /** Источник, который своих имён не называет: его спрашивают по имени — на этом имени и смотрят. */
    private static final class Silent extends PropertySource<Object> implements Watched {

        private final PropertySource<?> any;
        private final Look look;

        private Silent(PropertySource<?> any, Object inside, Look look) {
            super(any.getName(), inside);
            this.any = any;
            this.look = look;
        }

        @Override public Look look() { return look; }
        @Override public Object getProperty(String name) { return look.at(name); }
        @Override public boolean containsProperty(String name) { return any.containsProperty(name); }
    }
}
