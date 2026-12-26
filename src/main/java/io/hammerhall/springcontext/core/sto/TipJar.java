package io.hammerhall.springcontext.core.sto;

/**
 * Копилка для чаевых: что в неё положили, то в ней и лежит.
 */
public final class TipJar {

    private int rubles;

    /** Положить чаевые. */
    public synchronized void put(int rubles) {
        if (rubles <= 0) {
            throw new IllegalArgumentException("Чаевые — хотя бы рубль: " + rubles);
        }
        this.rubles += rubles;
    }

    /** Сколько в копилке, в рублях. */
    public synchronized int rubles() {
        return rubles;
    }
}
