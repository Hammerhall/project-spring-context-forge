package io.hammerhall.springcontext.core.auc;

/**
 * Звонок в фойе: зовёт гостей в зал.
 */
public final class HallBell {

    private int rings;

    /** Дать звонок: {@code звонок 1: просим в зал}. */
    public synchronized String ring() {
        return "звонок " + ++rings + ": просим в зал";
    }
}
