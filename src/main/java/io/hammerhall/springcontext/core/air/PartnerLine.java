package io.hammerhall.springcontext.core.air;

/**
 * Линия к партнёрам авиакомпании: гостинице, автобусному парку, ресторану. Партнёр считает каждое обращение.
 */
@FunctionalInterface
public interface PartnerLine {

    /**
     * Обратиться к партнёру один раз: {@code ask("гостиница", "SU-20")}. Партнёр не ответил —
     * {@link PartnerSilentException}.
     */
    String ask(String partner, String flight);
}
