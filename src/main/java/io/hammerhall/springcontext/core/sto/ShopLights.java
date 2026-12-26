package io.hammerhall.springcontext.core.sto;

/**
 * Свет в магазине.
 */
public final class ShopLights {

    private int timesOff;

    /** Погасить. */
    public synchronized void off() {
        timesOff++;
    }

    /** Сколько раз его гасили. */
    public synchronized int timesOff() {
        return timesOff;
    }
}
