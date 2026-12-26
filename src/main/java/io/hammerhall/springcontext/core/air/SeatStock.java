package io.hammerhall.springcontext.core.air;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Места одного хозяина. Сначала их нет: хозяин выставляет места сам, рейс за рейсом.
 */
public final class SeatStock implements SeatSource {

    private final String owner;
    private final Map<String, List<String>> seats = new HashMap<>();

    /**
     * @param owner чьи места: «партнёры»
     */
    public SeatStock(String owner) {
        this.owner = Objects.requireNonNull(owner, "owner");
    }

    /** Чьи места. */
    public String owner() {
        return owner;
    }

    /** Выставить место на рейс. */
    public synchronized void offer(String flight, String seat) {
        seats.computeIfAbsent(flight, f -> new ArrayList<>()).add(seat);
    }

    @Override
    public synchronized List<String> free(String flight) {
        return List.copyOf(seats.getOrDefault(flight, List.of()));
    }
}
