package io.hammerhall.springcontext.core.sto;

/** Банк, который даёт рассрочку. */
@FunctionalInterface
public interface CreditBank {

    /**
     * Спросить о рассрочке для этого покупателя.
     *
     * @return номер договора
     * @throws LineDown      связь оборвалась, и что решил банк, неизвестно
     * @throws CreditRefused банк отказал
     */
    String decide(String buyer);
}
