package io.hammerhall.springcontext.core.air;

import java.util.List;

/**
 * Аэродром из этих ящиков не собрать.
 */
public class AssemblyException extends RuntimeException {

    private final String reason;
    private final transient List<Class<?>> types;

    /**
     * @param reason почему: {@code некого дать}, {@code подходит не один}, {@code круг}
     * @param types  о ком речь, по порядку
     */
    public AssemblyException(String reason, List<Class<?>> types) {
        super(reason + ": " + String.join(" → ", types.stream().map(Class::getSimpleName).toList()));
        this.reason = reason;
        this.types = List.copyOf(types);
    }

    /** Почему. */
    public String reason() {
        return reason;
    }

    /** О ком речь. */
    public List<Class<?>> types() {
        return types;
    }
}
