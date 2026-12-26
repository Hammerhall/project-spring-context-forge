package io.hammerhall.springcontext.core.sto;

/** Ручной терминал для оплаты картой. Новый — уже включён. */
public class HandTerminal implements AutoCloseable {

    private boolean on = true;

    /** Включить. */
    public synchronized void turnOn() {
        on = true;
    }

    /** Выключить. */
    @Override
    public synchronized void close() {
        on = false;
    }

    /** Горит ли экран. */
    public synchronized boolean on() {
        return on;
    }
}
