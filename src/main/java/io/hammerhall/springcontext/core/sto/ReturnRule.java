package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Правило возврата.
 *
 * @param goods какой товар
 * @param days  сколько дней его берут назад
 */
public record ReturnRule(String goods, int days) {

    public ReturnRule {
        Objects.requireNonNull(goods, "goods");
        if (days < 0) {
            throw new IllegalArgumentException("Так назад не берут: " + goods + ", дней " + days);
        }
    }
}
