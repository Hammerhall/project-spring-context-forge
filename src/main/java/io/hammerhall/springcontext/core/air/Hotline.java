package io.hammerhall.springcontext.core.air;

/**
 * Прямая линия с вышкой: по ней экипаж просит разрешение.
 */
public interface Hotline {

    /**
     * Спросить вышку и дождаться ответа. Вышка не взяла трубку — {@link NoAnswerException}. Взяла и отказала —
     * {@link IllegalStateException}.
     */
    String ask(String flight);
}
