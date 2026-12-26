package io.hammerhall.springcontext.core.auc;

/**
 * Правило шага: на сколько поднимают цену следующей ставкой.
 */
public interface StepRule {

    /** Шаг при такой цене: {@code 1 000 ₽}. */
    Money step(Money price);
}
