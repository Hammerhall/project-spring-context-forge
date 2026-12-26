package io.hammerhall.springcontext.core.sto;

import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/**
 * Отчёт: куда сколько раз звонили.
 */
public final class CallTotals {

    private final Map<String, Integer> totals = new TreeMap<>();

    /** Ещё один звонок. */
    public synchronized void add(String where) {
        totals.merge(Objects.requireNonNull(where, "where"), 1, Integer::sum);
    }

    /** Куда → сколько раз. */
    public synchronized Map<String, Integer> totals() {
        return Map.copyOf(totals);
    }
}
