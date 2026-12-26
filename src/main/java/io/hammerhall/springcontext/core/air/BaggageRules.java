package io.hammerhall.springcontext.core.air;

/**
 * Правила ручной клади на сезон.
 */
public interface BaggageRules {

    /** Сколько килограммов можно взять с собой в салон. */
    int limit();

    /** Плата за каждый килограмм сверх нормы, рубли. */
    int fee();
}
