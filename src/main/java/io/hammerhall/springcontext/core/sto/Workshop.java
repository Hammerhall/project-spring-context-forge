package io.hammerhall.springcontext.core.sto;

/**
 * Мастерская магазина: собирает телескопы и ведёт счёт сборкам.
 */
public final class Workshop {

    private int assembled;

    /** Собрать телескоп: каждый вызов — новая сборка. */
    public synchronized Telescope assembleTelescope() {
        assembled++;
        return new Telescope(assembled);
    }

    /** Сколько телескопов собрано. */
    public synchronized int assembled() {
        return assembled;
    }
}
