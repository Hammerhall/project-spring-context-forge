package io.hammerhall.springcontext.core.sto;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Книга дежурного: что было за день.
 */
public class DutyBook {

    private final List<String> lines = new ArrayList<>();

    /** Записать строку. */
    public synchronized void write(String line) {
        lines.add(Objects.requireNonNull(line, "line"));
    }

    /** Все строки, по порядку. */
    public synchronized List<String> lines() {
        return List.copyOf(lines);
    }
}
