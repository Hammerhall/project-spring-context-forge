package io.hammerhall.springcontext.core.air;

import java.util.ArrayList;
import java.util.List;

/**
 * Перрон: здесь встречают самолёт. Помнит, что и в каком порядке сделали.
 */
public final class Apron {

    private final List<String> done = new ArrayList<>();

    /** Подать трап. */
    public void bringStairs(String flight) {
        note(flight, "трап подан");
    }

    /** Открыть люк. */
    public void openDoor(String flight) {
        note(flight, "люк открыт");
    }

    /** Позвать автобус. */
    public void callBus(String flight) {
        note(flight, "автобус вызван");
    }

    private synchronized void note(String flight, String what) {
        done.add(flight + ": " + what);
    }

    /** Что сделано, по порядку: {@code SU1402: трап подан}. */
    public synchronized List<String> done() {
        return List.copyOf(done);
    }
}
