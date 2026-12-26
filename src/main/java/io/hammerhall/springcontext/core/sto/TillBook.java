package io.hammerhall.springcontext.core.sto;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Книга учёта касс: что у них просили.
 */
public class TillBook {

    private final List<String> lines = new ArrayList<>();

    /** Записать обращение: {@code pay}. */
    public synchronized void note(String what) {
        lines.add(Objects.requireNonNull(what, "what"));
    }

    /** Все обращения, по порядку. */
    public synchronized List<String> lines() {
        return List.copyOf(lines);
    }
}
