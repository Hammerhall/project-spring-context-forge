package io.hammerhall.springcontext.core.auc;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Вахта: здесь висят ключи от залов. Взяли ключ — вахтёр пишет, что он на руках, сдали — вычёркивает.
 */
public final class KeyRack {

    private final Set<String> taken = new LinkedHashSet<>();

    /** Взять ключ от зала. Ключ уже на руках — {@link IllegalStateException}: он один. */
    public synchronized void take(String hall) {
        if (!taken.add(hall)) {
            throw new IllegalStateException("Ключ уже на руках: " + hall);
        }
    }

    /** Сдать ключ от зала. Ключ и так на вахте — {@link IllegalStateException}. */
    public synchronized void giveBack(String hall) {
        if (!taken.remove(hall)) {
            throw new IllegalStateException("Ключ и так на вахте: " + hall);
        }
    }

    /** Какие ключи сейчас на руках — в том порядке, в каком их взяли. */
    public synchronized List<String> taken() {
        return List.copyOf(taken);
    }
}
