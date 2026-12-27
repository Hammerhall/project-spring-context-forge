package io.hammerhall.springcontext.core.sto;

/**
 * Обход витрин магазина.
 */
public interface WindowRound {

    /** Обойти все витрины один раз. Вернулся — обход кончился. */
    void makeRound();
}
