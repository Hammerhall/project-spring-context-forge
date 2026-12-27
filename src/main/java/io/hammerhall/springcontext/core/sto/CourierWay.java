package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Курьер.
 *
 * @param kind  вид
 * @param title как называется у покупателя
 * @param fee сколько стоит, в рублях
 */
public record CourierWay(String kind, String title, Integer fee) implements WayToBuyer {

    public CourierWay {
        Objects.requireNonNull(title, "нет title");
        Objects.requireNonNull(fee, "нет fee");
    }
}
