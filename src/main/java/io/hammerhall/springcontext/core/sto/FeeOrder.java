package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Заказ, который повезут.
 *
 * @param buyer чей: номер карты покупателя, у каждого свой
 * @param grams сколько весит
 */
public record FeeOrder(String buyer, int grams) {

    public FeeOrder {
        Objects.requireNonNull(buyer, "buyer");
    }
}
