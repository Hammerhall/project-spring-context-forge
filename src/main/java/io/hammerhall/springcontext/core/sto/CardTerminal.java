package io.hammerhall.springcontext.core.sto;

/**
 * Терминал: списывает деньги с карты покупателя.
 */
public interface CardTerminal {

    /** Списать деньги за заказ. Оборвалась связь — {@link LineDown}: в этом случае банк денег не списал. */
    void charge(String order);
}
