package io.hammerhall.springcontext.core.air;

import java.util.List;

/**
 * Телеграмму не прочесть: имени нет в книге или значения ходят по кругу.
 */
public class SignalException extends RuntimeException {

    private final transient List<String> path;

    /**
     * @param reason что случилось: {@code нет в книге} или {@code круг}
     * @param path   имена по порядку: от первого до того, на котором остановились
     */
    public SignalException(String reason, List<String> path) {
        super(reason + ": " + String.join(" → ", path));
        this.path = List.copyOf(path);
    }

    /** Имена по порядку. */
    public List<String> path() {
        return path;
    }
}
