package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Стол торгов: здесь продают обычные вещи.
 */
public final class SaleTable {

    private final StepRule rule;

    public SaleTable(StepRule rule) {
        this.rule = Objects.requireNonNull(rule, "rule");
    }

    /** По какому правилу поднимают цену. */
    public StepRule rule() {
        return rule;
    }

    /** Табличка на столе: {@code цена 18 000 ₽ · шаг 1 000 ₽}. */
    public String sign(Money price) {
        return "цена " + price + " · шаг " + rule.step(price);
    }
}
