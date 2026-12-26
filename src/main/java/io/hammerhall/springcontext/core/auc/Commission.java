package io.hammerhall.springcontext.core.auc;

import java.math.BigDecimal;

/**
 * Комиссия дома: какую долю цены он берёт себе.
 */
public interface Commission {

    /** Сколько процентов: {@code 12.5}. */
    BigDecimal percent();
}
