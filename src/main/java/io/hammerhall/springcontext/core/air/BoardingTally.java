package io.hammerhall.springcontext.core.air;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Учёт посадок: сколько человек сели в каждый рейс.
 */
public class BoardingTally {

    private final Map<String, Integer> seated = new ConcurrentHashMap<>();

    /** Сел ещё один. */
    public void add(String flight) {
        seated.merge(flight, 1, Integer::sum);
    }

    /** Сколько село; о рейсе не слышали — ноль. */
    public int count(String flight) {
        return seated.getOrDefault(flight, 0);
    }
}
