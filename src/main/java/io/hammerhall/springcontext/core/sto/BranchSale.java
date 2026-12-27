package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Покупка в филиале, ещё без скидки.
 *
 * @param branch филиал: {@code Самара}
 * @param card   номер карты покупателя
 * @param rubles за сколько
 */
public record BranchSale(String branch, String card, int rubles) {

    public BranchSale {
        Objects.requireNonNull(branch, "branch");
        Objects.requireNonNull(card, "card");
    }
}
