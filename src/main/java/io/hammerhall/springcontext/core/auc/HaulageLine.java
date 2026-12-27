package io.hammerhall.springcontext.core.auc;

import java.util.concurrent.CompletableFuture;

/**
 * Телефонная линия к перевозчикам: у каждого своё имя, а говорят с ними одинаково.
 */
public interface HaulageLine {

    /** Спросить цену: разговор идёт, пока метод не ответил. */
    String price(String carrier, String lot);

    /** Заказать машину: ответ придёт позже, и разговор идёт, пока его нет. */
    CompletableFuture<String> order(String carrier, String lot);
}
