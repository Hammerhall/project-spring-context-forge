package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Товар приняли на склад.
 *
 * @param goods что приняли
 * @param cost  почём купили у поставщика, в рублях; 0 — подарок
 */
public record Accepted(String goods, int cost) {

    public Accepted {
        Objects.requireNonNull(goods, "goods");
        if (cost < 0) {
            throw new IllegalArgumentException("Закупочная цена меньше нуля: " + cost);
        }
    }
}
