package io.hammerhall.springcontext.core.sto;

import java.util.Map;

/**
 * Скидка по карте: чем чаще покупатель приходит, тем она больше, — рубль с сотни за каждый приход, но не больше двадцати.
 * Картотеку читает один раз, когда его создают.
 */
public final class CardDiscount implements DiscountRule {

    private final Map<String, Integer> visits;

    public CardDiscount(CardFile cards) {
        this.visits = Map.copyOf(cards.read());
    }

    @Override
    public int discount(BranchSale sale) {
        return sale.rubles() / 100 * Math.min(20, visits.getOrDefault(sale.card(), 0));
    }
}
