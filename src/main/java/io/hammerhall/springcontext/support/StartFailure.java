package io.hammerhall.springcontext.support;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import org.springframework.boot.context.properties.bind.BindException;
import org.springframework.boot.context.properties.bind.UnboundConfigurationPropertiesException;
import org.springframework.boot.context.properties.bind.validation.BindValidationException;
import org.springframework.boot.context.properties.source.InvalidConfigurationPropertyValueException;
import org.springframework.util.PlaceholderResolutionException;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;

/**
 * Почему приложение не поднялось: вся цепочка причин, а не одна глубокая, и имена настроек, на которых оно споткнулось.
 *
 * <pre>{@code
 * StartFailure failure = AppTask.of(Task.Config.class).property("house.commission", 60).startFailure();
 * assertNotNull(failure, "приложение поднялось с комиссией 60");
 * assertEquals(Set.of("house.commission"), failure.settings());
 * }</pre>
 */
public final class StartFailure {

    private static final Pattern CAMEL = Pattern.compile("([a-z0-9])([A-Z])");

    private final List<Throwable> causes;

    StartFailure(Throwable failure) { this.causes = Walls.causes(failure); }

    /** Цепочка причин: первая — то, что бросил запуск, последняя — самая глубокая. */
    public List<Throwable> causes() { return causes; }

    /** Самая глубокая причина. */
    public Throwable root() { return causes.getLast(); }

    /** Причина этого вида где-нибудь в цепочке; {@code null} — такой нет. */
    public <T extends Throwable> T cause(Class<T> type) {
        return causes.stream().filter(type::isInstance).map(type::cast).findFirst().orElse(null);
    }

    /** Тексты всей цепочки — по строке на причину. */
    public String text() { return String.join("\n", causes.stream().map(StartFailure::say).toList()); }

    /**
     * Настройки, на которых запуск споткнулся, — именами, как в файле: {@code house.hall.seats}. Границы, непонятное
     * значение, лишняя строка при строгом разборе, ссылка {@code ${…}} в никуда. Пусто — дело не в настройке; у
     * {@code @Value} с непонятным значением имени Spring не сообщает.
     */
    public Set<String> settings() {
        Set<String> names = new LinkedHashSet<>();
        String section = null;
        for (Throwable cause : causes) {
            switch (cause) {
                case BindValidationException e -> e.getValidationErrors().getAllErrors().forEach(error ->
                        names.add(e.getValidationErrors().getName() + (error instanceof FieldError field ? "." + dashed(field.getField()) : "")));
                case UnboundConfigurationPropertiesException e ->
                        e.getUnboundProperties().forEach(property -> names.add(property.getName().toString()));
                case PlaceholderResolutionException e -> names.add(e.getPlaceholder());
                case InvalidConfigurationPropertyValueException e -> names.add(e.getName());
                case BindException e -> section = e.getName().toString();
                default -> { }
            }
        }
        if (names.isEmpty() && section != null) {
            names.add(section);
        }
        return names;
    }

    /** {@code hall.maxSeats} → {@code hall.max-seats}: так имя стоит в файле. */
    private static String dashed(String field) {
        return CAMEL.matcher(field).replaceAll(m -> m.group(1) + "-" + m.group(2).toLowerCase(Locale.ROOT));
    }

    /** Одной фразой — для сообщения ученику: настройка, значение и что с ним не так. */
    String explain() {
        BindValidationException invalid = cause(BindValidationException.class);
        if (invalid != null) {
            return String.join("; ", invalid.getValidationErrors().getAllErrors().stream()
                    .map(error -> explain(invalid.getValidationErrors().getName().toString(), error)).toList());
        }
        Set<String> settings = settings();
        return (settings.isEmpty() ? "" : "настройка " + String.join(", ", settings) + " — ") + say(root());
    }

    private static String explain(String section, ObjectError error) {
        return error instanceof FieldError field
                ? "настройка " + section + "." + dashed(field.getField()) + ": " + field.getRejectedValue() + " — " + field.getDefaultMessage()
                : "раздел " + section + " — " + error.getDefaultMessage();
    }

    private static String say(Throwable cause) {
        return cause.getClass().getSimpleName() + ": " + SettingsGuard.firstLines(cause.getMessage(), 8);
    }

    @Override public String toString() { return explain(); }
}
