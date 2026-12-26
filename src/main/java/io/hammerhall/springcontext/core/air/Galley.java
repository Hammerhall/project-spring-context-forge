package io.hammerhall.springcontext.core.air;

/**
 * Бортовая кухня: выдаёт воду из запаса, который погрузили перед рейсом.
 */
public final class Galley {

    private int bottles;

    /**
     * @param bottles сколько бутылок воды погрузили
     */
    public Galley(int bottles) {
        if (bottles < 0) {
            throw new IllegalArgumentException("Бутылок не бывает меньше нуля: " + bottles);
        }
        this.bottles = bottles;
    }

    /** Выдать столько бутылок. {@code false} — столько не осталось, и не выдано ни одной. */
    public synchronized boolean give(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("Просят хотя бы одну бутылку: " + count);
        }
        if (count > bottles) {
            return false;
        }
        bottles -= count;
        return true;
    }

    /** Сколько бутылок осталось. */
    public synchronized int left() {
        return bottles;
    }
}
