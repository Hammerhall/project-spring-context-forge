package io.hammerhall.springcontext.core.auc;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Ведомость торгов: что и когда открыли, строка за строкой.
 */
public final class SaleLedger {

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
