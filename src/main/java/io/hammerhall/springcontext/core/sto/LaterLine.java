package io.hammerhall.springcontext.core.sto;

import java.util.concurrent.CompletableFuture;

/** Телефон поставщика. */
@FunctionalInterface
public interface LaterLine {

    /**
     * Заказать товар.
     *
     * @return обещание: когда поставщик ответит, в нём будет номер заказа
     * @throws LineDown трубку не взяли сразу
     */
    CompletableFuture<String> order(String goods);
}
