package io.hammerhall.springcontext.core.sto;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Счёт обращений к службам.
 */
public final class CallTally {

    private final List<String> lines = new ArrayList<>();

    /** Отметить обращение: {@code count("Storekeeper", "issue")}. */
    public synchronized void count(String service, String method) {
        lines.add(Objects.requireNonNull(service, "service") + "." + Objects.requireNonNull(method, "method"));
    }

    /** Все обращения, по порядку: {@code Storekeeper.issue}. */
    public synchronized List<String> lines() {
        return List.copyOf(lines);
    }
}
