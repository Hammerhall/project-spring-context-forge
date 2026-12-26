package io.hammerhall.springcontext.core.auc;

/**
 * Правила ставок: какой может быть следующая ставка.
 */
public interface BidRules {

    /** Самая маленькая ставка, которую примут при текущей цене. */
    Money minimumNext(Money current);
}
