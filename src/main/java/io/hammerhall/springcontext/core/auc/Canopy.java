package io.hammerhall.springcontext.core.auc;

/**
 * Навес над крыльцом дома.
 */
public class Canopy implements AutoCloseable {

    private boolean folded;

    /** Сложен ли навес. */
    public boolean isFolded() {
        return folded;
    }

    /** Сложить навес на ночь. */
    @Override
    public void close() {
        folded = true;
    }
}
