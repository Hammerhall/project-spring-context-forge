package io.hammerhall.springcontext.core.air;

import java.time.Duration;

/**
 * Диспетчер подхода: у него спрашивают полосу для борта, который кружит над аэропортом.
 */
public interface Approach {

    /**
     * Спросить полосу и слушать ответ. Ответил — вернуть его слова: {@code полоса 2}. Не ответил —
     * {@link NoAnswerException}; занято — она же, и сразу.
     *
     * @param flight рейс: {@code SU-20}
     * @param listen сколько слушать; ноль или меньше — не слушать вовсе, это тоже «не ответил»
     */
    String ask(String flight, Duration listen);
}
