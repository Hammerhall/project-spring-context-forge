package io.hammerhall.springcontext.core.air;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Журнал наземных служб. Номер рейса ставят один раз, и дальше он стоит на каждой строке, которую пишет этот же поток.
 */
public final class GroundLog {

    private final ThreadLocal<String> flight = new ThreadLocal<>();
    private final List<String> lines = new CopyOnWriteArrayList<>();

    /** Номер рейса, который сейчас стоит у этого потока; {@code null} — никакого. */
    public String flight() {
        return flight.get();
    }

    /** Поставить номер рейса; {@code null} — дальше без номера. */
    public void flight(String number) {
        flight.set(number);
    }

    /** Записать строку: {@code [SU-20] трап подан}, а без номера — {@code [] трап подан}. */
    public void write(String text) {
        String number = flight.get();
        lines.add("[" + (number == null ? "" : number) + "] " + text);
    }

    /** Все строки по порядку. */
    public List<String> lines() {
        return List.copyOf(lines);
    }
}
