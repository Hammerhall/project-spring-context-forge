package io.hammerhall.springcontext.core.air;

/**
 * Продажа билетов.
 */
public interface TicketSale {

    /** Продать билет за столько рублей и ответить, что вышло. */
    String sell(int rubles);
}
