package io.hammerhall.springcontext.core.sto;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Тетрадь у выхода: кто закрылся — по порядку. */
public final class ClosingBook {

    private final List<String> lines = new ArrayList<>();

    /** Записать: {@code касса 1 закрыта}. */
    public synchronized void write(String line) {
        lines.add(Objects.requireNonNull(line, "line"));
    }

    /** Что записано на эту минуту. */
    public synchronized List<String> lines() {
        return List.copyOf(lines);
    }
}
