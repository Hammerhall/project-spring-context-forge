package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Сигнализация: о каждой открытой двери делает запись в журнал.
 */
public class Alarm {

    private final Logbook logbook;

    /** Сигнализация, которая пишет в этот журнал. */
    public Alarm(Logbook logbook) {
        this.logbook = Objects.requireNonNull(logbook, "logbook");
    }

    /** Кто-то открыл дверь. */
    public void opened(String door) {
        logbook.write("открыта дверь: " + door);
    }
}
