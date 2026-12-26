package io.hammerhall.springcontext.core.auc;

/**
 * Что дом узнал о вещи.
 */
public enum SearchAnswer {

    /** Не ищут: вещь можно принять. */
    CLEAR,

    /** Ищут: вещь краденая. */
    WANTED,

    /** Узнать не удалось. */
    UNKNOWN
}
