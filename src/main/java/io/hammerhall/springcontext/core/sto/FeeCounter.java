package io.hammerhall.springcontext.core.sto;

/** Расчёт доставки: сколько взять с покупателя. */
public interface FeeCounter {

    /** Сколько рублей стоит довезти этот заказ. */
    int rubles(FeeOrder order);
}
