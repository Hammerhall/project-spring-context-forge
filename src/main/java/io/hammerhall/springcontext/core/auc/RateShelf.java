package io.hammerhall.springcontext.core.auc;

import java.math.BigDecimal;

/**
 * Полка, на которой лежит вчерашний курс.
 */
public interface RateShelf {

    /** Вчерашний курс: сколько рублей за евро. */
    BigDecimal yesterday();
}
