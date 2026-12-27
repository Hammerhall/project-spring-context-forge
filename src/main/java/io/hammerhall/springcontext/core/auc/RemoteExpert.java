package io.hammerhall.springcontext.core.auc;

import java.util.concurrent.CompletableFuture;

/**
 * Эксперт в другом городе. Отвечает не сразу: сначала обещает, потом называет цену.
 */
public interface RemoteExpert {

    /** Попросить оценку. Возвращается сразу; в обещании будет цена или ошибка. */
    CompletableFuture<Money> appraise(String lot);
}
