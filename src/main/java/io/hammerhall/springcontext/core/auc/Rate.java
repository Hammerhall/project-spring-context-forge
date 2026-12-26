package io.hammerhall.springcontext.core.auc;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Курс евро, по которому идут торги.
 *
 * @param value     сколько рублей за евро
 * @param yesterday вчерашний ли он: такой курс на табло помечают
 */
public record Rate(BigDecimal value, boolean yesterday) {

    public Rate {
        Objects.requireNonNull(value, "value");
    }

    /** Строка табло: {@code евро 98.40}, вчерашний — {@code евро 98.10 (вчерашний)}. */
    @Override
    public String toString() {
        return "евро " + value.toPlainString() + (yesterday ? " (вчерашний)" : "");
    }
}
