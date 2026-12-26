package io.hammerhall.springcontext.core.air;

/**
 * Диспетчерская: отвечает рейсам, которые просят посадку.
 */
public interface Tower {

    /**
     * Ответить рейсу — одной фразой по рации: {@code SU1402, посадку разрешаю}, а если полоса занята —
     * {@code SU1402, уходите на второй круг}.
     */
    void answer(String flight, boolean runwayFree);
}
