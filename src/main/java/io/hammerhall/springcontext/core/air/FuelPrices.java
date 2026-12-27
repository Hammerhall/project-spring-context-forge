package io.hammerhall.springcontext.core.air;

/**
 * Поставщик цен на топливо.
 */
public interface FuelPrices extends AutoCloseable {

    /** Цена тонны в аэропорту, в рублях. */
    int tonne(String airport);
}
