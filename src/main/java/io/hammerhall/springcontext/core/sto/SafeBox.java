package io.hammerhall.springcontext.core.sto;

/**
 * Сейф магазина.
 */
public interface SafeBox {

    /** Положить деньги; ответ — сколько теперь внутри. */
    int put(int rubles);
}
