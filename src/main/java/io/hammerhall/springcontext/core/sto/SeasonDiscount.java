package io.hammerhall.springcontext.core.sto;

/**
 * Скидка по сезону: пять рублей с каждой сотни, кто бы ни покупал.
 */
public final class SeasonDiscount implements DiscountRule {

    @Override
    public int discount(BranchSale sale) {
        return sale.rubles() / 100 * 5;
    }
}
