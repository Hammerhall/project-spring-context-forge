package io.hammerhall.springcontext.core.air;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Бортовой журнал: всё, что случилось за полёт, строка за строкой. Записанное не стирают.
 */
public final class BlackBox {

    private final List<String> lines = new ArrayList<>();

    /** Дописать строку. */
    public synchronized void write(String line) {
        lines.add(Objects.requireNonNull(line, "line"));
    }

    /** Все строки по порядку. */
    public synchronized List<String> lines() {
        return List.copyOf(lines);
    }
}
