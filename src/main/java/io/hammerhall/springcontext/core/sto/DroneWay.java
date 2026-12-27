package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Дрон.
 *
 * @param kind  вид
 * @param title как называется у покупателя
 * @param maxKg сколько поднимет, в килограммах
 */
public record DroneWay(String kind, String title, Double maxKg) implements WayToBuyer {

    public DroneWay {
        Objects.requireNonNull(title, "нет title");
        Objects.requireNonNull(maxKg, "нет maxKg");
    }
}
