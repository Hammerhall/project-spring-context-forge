package io.hammerhall.springcontext.core.air;

/**
 * Огонёк у прибора на экране.
 */
public enum Light {

    /** Исправен. */
    GREEN,
    /** Сбой, но ещё не авария. */
    YELLOW,
    /** Авария: аэропорт закрывают. */
    RED
}
