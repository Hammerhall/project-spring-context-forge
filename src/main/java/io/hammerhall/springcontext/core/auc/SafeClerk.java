package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Приёмщик: берёт вещь у хозяина и убирает её в сейф.
 */
public final class SafeClerk {

    private final IronSafe safe;

    public SafeClerk(IronSafe safe) {
        this.safe = Objects.requireNonNull(safe, "safe");
    }

    /** Принять вещь; ответ — расписка. */
    public String accept(String thing) {
        safe.put(thing);
        return thing + " — в сейфе «" + safe.maker() + "»";
    }
}
