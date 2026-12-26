package io.hammerhall.springcontext.core.air;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Главная стойка посадки: помнит, кто сидит в самолёте.
 */
public class MainDesk implements BoardingDesk {

    private final Map<String, Set<String>> aboard = new ConcurrentHashMap<>();

    @Override
    @Tallied
    public void board(String flight, String passenger) {
        if (!aboard.computeIfAbsent(flight, f -> ConcurrentHashMap.newKeySet()).add(passenger)) {
            throw new IllegalStateException(passenger + " уже сидит в рейсе " + flight);
        }
    }

    @Override
    public void boardFamily(String flight, List<String> passengers) {
        passengers.forEach(passenger -> board(flight, passenger));
    }

    /** Кто сидит в самолёте. */
    public Set<String> aboard(String flight) {
        return Set.copyOf(aboard.getOrDefault(flight, Set.of()));
    }
}
