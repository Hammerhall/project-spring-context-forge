package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Товар оценили.
 *
 * @param goods что оценили
 * @param price почём продавать, в рублях
 */
public record Priced(String goods, int price) {

    public Priced {
        Objects.requireNonNull(goods, "goods");
    }
}
