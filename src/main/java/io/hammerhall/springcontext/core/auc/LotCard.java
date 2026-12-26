package io.hammerhall.springcontext.core.auc;

/**
 * Карточка лота.
 *
 * @param lotTitle   что это: «самовар»
 * @param startPrice с какой цены начинали торги, в рублях
 */
public record LotCard(String lotTitle, int startPrice) {
}
