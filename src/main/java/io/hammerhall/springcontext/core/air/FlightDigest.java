package io.hammerhall.springcontext.core.air;

import java.util.List;

/**
 * Сводка по рейсам: о каких рейсах она рассказывает и кому её нести.
 *
 * @param flights номера рейсов по порядку: {@code SU1402}
 * @param readers кому сводка, по порядку: «табло», «справочная»; никого — остаётся у дежурного
 */
public record FlightDigest(List<String> flights, List<String> readers) {

    public FlightDigest {
        flights = List.copyOf(flights);
        readers = List.copyOf(readers);
        if (flights.isEmpty()) {
            throw new IllegalArgumentException("Сводка ни о чём: рейсов нет");
        }
    }

    /** Первая строка сводки: {@code Рейсы SU1402, SU34 — для: табло; справочная}. */
    public String title() {
        return "Рейсы " + String.join(", ", flights)
                + " — для: " + (readers.isEmpty() ? "дежурный" : String.join("; ", readers));
    }
}
