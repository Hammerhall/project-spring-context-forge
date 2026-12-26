package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Сколько кассир пробивает сам, без старшего.
 *
 * @param max самая большая такая сумма
 */
public record TillLimit(Money max) {

    public TillLimit {
        Objects.requireNonNull(max, "max");
    }

    /** Нужно ли звать старшего ради покупки на такую сумму. */
    public boolean needsSenior(Money sum) {
        return sum.compareTo(max) > 0;
    }
}
