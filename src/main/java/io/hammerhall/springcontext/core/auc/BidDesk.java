package io.hammerhall.springcontext.core.auc;

/**
 * Стол ставок: за ним аукционист решает, принять ли ставку. Думает столько, сколько ему нужно.
 */
public interface BidDesk {

    /**
     * Ответ аукциониста на ставку: {@code принята} или {@code мало}.
     *
     * @param lotNumber номер лота: {@code L-101}
     * @param bid       сколько предложили
     */
    String answer(String lotNumber, Money bid);
}
