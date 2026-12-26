package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Записка покупателю: его ставка принята.
 *
 * @param buyer кому: {@code Анна Ильина}
 * @param bid   какая ставка принята
 */
public record BuyerNote(String buyer, Money bid) {

    public BuyerNote {
        Objects.requireNonNull(buyer, "buyer");
        Objects.requireNonNull(bid, "bid");
    }
}
