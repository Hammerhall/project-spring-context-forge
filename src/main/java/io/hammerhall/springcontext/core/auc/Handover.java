package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Чем кончилась передача вещи со склада в зал.
 *
 * @param outcome исход
 * @param note    что сказала бригада
 */
public record Handover(Outcome outcome, String note) {

    /** Исход передачи. */
    public enum Outcome {
        /** Вещь на месте. */
        DONE,
        /** Передачу отложили: вещь цела и осталась, где была. */
        POSTPONED,
        /** Вещь разбили. */
        BROKEN
    }

    public Handover {
        Objects.requireNonNull(outcome, "outcome");
        Objects.requireNonNull(note, "note");
    }
}
