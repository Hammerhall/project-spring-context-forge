package io.hammerhall.springcontext.core.auc;

import java.math.BigDecimal;

/**
 * Банк, который каждое утро сообщает курс евро.
 */
public interface RateSource {

    /**
     * Спросить сегодняшний курс: сколько рублей за евро.
     *
     * @throws RateUnavailableException банк не ответил
     */
    BigDecimal today();
}
