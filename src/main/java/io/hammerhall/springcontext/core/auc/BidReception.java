package io.hammerhall.springcontext.core.auc;

/**
 * Приём ставок: решает, принять ли ставку, и посылает покупателю записку.
 */
public interface BidReception {

    /**
     * Предложить ставку.
     *
     * @param buyer кто предлагает: {@code Анна Ильина}
     * @param price сколько за вещь дают сейчас
     * @param bid   сколько предлагает покупатель
     * @return принята ли ставка: она больше той, что дают сейчас
     */
    boolean offer(String buyer, Money price, Money bid);
}
