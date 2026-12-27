package io.hammerhall.springcontext.core.air;

/**
 * Поставщик погоды: сводку просят у него по телефону.
 */
public interface WeatherLine extends AutoCloseable {

    /** Погода в аэропорту. */
    String report(String airport);
}
