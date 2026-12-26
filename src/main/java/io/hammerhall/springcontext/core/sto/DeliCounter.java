package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Прилавок с продуктами: сыр, колбаса, рыба.
 */
public final class DeliCounter {

    /** Взвесить и завернуть: {@code сыр, 300 г}. */
    public String wrap(String goods, int grams) {
        return Objects.requireNonNull(goods, "goods") + ", " + grams + " г";
    }
}
