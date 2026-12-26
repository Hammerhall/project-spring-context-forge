package io.hammerhall.springcontext.core.air;

import java.util.Map;

/**
 * Расписание вылетов.
 *
 * @param owner   кто составил: {@code сеть}, {@code Казань}
 * @param flights номер рейса и время вылета: {@code SU-20 → 10:40}
 */
public record Timetable(String owner, Map<String, String> flights) {

    public Timetable {
        flights = Map.copyOf(flights);
    }

    /** Когда вылет: {@code 10:40}; рейса нет — {@code не летит}. */
    public String departure(String flight) {
        return flights.getOrDefault(flight, "не летит");
    }
}
