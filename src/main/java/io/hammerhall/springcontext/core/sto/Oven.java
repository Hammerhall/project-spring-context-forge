package io.hammerhall.springcontext.core.sto;

import java.util.Objects;
import java.util.Optional;

/** Печь в магазинной пекарне. Без вытяжки жарко топить нельзя: в зале будет дым. */
public final class Oven {

    private static final int GENTLE = 200;
    private static final int FULL = 280;

    private final Hood hood;

    /** Печь без вытяжки. */
    public Oven() {
        this.hood = null;
    }

    /** Печь, у которой дым уводит эта вытяжка. */
    public Oven(Hood hood) {
        this.hood = Objects.requireNonNull(hood, "hood");
    }

    /** До скольких градусов она греет. */
    public int heat() {
        return hood == null ? GENTLE : FULL;
    }

    /** Вытяжка, с которой она работает; пусто — работает без вытяжки. */
    public Optional<Hood> hood() {
        return Optional.ofNullable(hood);
    }
}
