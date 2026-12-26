package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * План зала: по нему рабочие расставляют мебель.
 */
public final class HallPlan {

    private final HallDefaults hall;

    public HallPlan(HallDefaults hall) {
        this.hall = Objects.requireNonNull(hall, "hall");
    }

    /** Одной строкой: {@code стульев 60 · номерков 80 · ковёр красный}. */
    public String line() {
        return "стульев " + hall.chairs() + " · номерков " + hall.paddles() + " · ковёр " + hall.carpet();
    }
}
