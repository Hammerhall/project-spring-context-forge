package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Никто из специалистов дома не знает толка в этой вещи.
 */
public class NobodyKnowsException extends RuntimeException {

    private final Lot lot;

    public NobodyKnowsException(Lot lot) {
        super("Никто не знает толка в вещи: " + Objects.requireNonNull(lot, "lot").title());
        this.lot = lot;
    }

    /** Какую вещь не смогли осмотреть. */
    public Lot lot() {
        return lot;
    }
}
