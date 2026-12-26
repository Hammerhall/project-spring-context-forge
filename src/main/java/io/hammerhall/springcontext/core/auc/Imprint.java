package io.hammerhall.springcontext.core.auc;

/**
 * Оттиск печати дома на бумаге.
 */
public interface Imprint {

    /** Поставить оттиск: бумага, на которой он уже стоит. */
    String on(String paper);
}
