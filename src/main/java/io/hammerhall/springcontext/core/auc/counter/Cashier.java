package io.hammerhall.springcontext.core.auc.counter;

import io.hammerhall.springcontext.core.auc.OffRecord;

/**
 * Кассир: берёт деньги с карты.
 */
public abstract class Cashier {

    /** Взять деньги. */
    public abstract String take(int rubles, @OffRecord String card);
}
