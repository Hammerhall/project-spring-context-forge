package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Покупка.
 *
 * @param receipt номер чека
 * @param item    что купили
 * @param rubles  за сколько
 */
public record Purchase(int receipt, String item, int rubles) {

    public Purchase {
        Objects.requireNonNull(item, "item");
    }
}
