package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Стол редкостей: вещи, которых в стране одна или две.
 */
public final class RareTable {

    private final StepRule rule;

    public RareTable(StepRule rule) {
        this.rule = Objects.requireNonNull(rule, "rule");
    }

    /** По какому правилу поднимают цену. */
    public StepRule rule() {
        return rule;
    }

    /** Табличка на столе: {@code редкость · цена 300 000 ₽ · шаг 30 000 ₽}. */
    public String sign(Money price) {
        return "редкость · цена " + price + " · шаг " + rule.step(price);
    }
}
