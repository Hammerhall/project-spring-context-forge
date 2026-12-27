package io.hammerhall.springcontext.core.sto;

/**
 * Правило скидки: сколько рублей снять с покупки.
 */
@FunctionalInterface
public interface DiscountRule {

    int discount(BranchSale sale);
}
