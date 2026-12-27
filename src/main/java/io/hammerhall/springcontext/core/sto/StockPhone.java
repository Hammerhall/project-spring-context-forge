package io.hammerhall.springcontext.core.sto;

/**
 * Телефон склада.
 */
public interface StockPhone {

    /** Сказать складу, что заказ оплачен. Оборвалась связь — {@link LineDown}: в этом случае склад ничего не записал. */
    void paid(String order);
}
