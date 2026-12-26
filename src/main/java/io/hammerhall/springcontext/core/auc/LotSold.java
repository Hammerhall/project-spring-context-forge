package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Лот продан: сообщение о том, что молоток упал.
 *
 * @param lotNumber номер лота: {@code L-101}
 * @param price     за сколько продан
 */
public record LotSold(String lotNumber, Money price) {

    public LotSold {
        Objects.requireNonNull(lotNumber, "lotNumber");
        Objects.requireNonNull(price, "price");
    }
}
