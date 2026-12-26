package io.hammerhall.springcontext.core.air;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Журнал полётов: какие рейсы вылетели за смену, по порядку.
 */
public final class FlightRecorder {

    private final List<String> departed = new ArrayList<>();

    /** Записать вылетевший рейс: {@code SU1402}. */
    public synchronized void departed(String flight) {
        departed.add(Objects.requireNonNull(flight, "flight"));
    }

    /** Вылетевшие рейсы по порядку. */
    public synchronized List<String> departed() {
        return List.copyOf(departed);
    }
}
