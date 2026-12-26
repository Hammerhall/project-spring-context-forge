package io.hammerhall.springcontext.core.auc;

/**
 * Обычный шаг: до ста тысяч торгуются по тысяче, дальше — по пять.
 */
public final class CommonStep implements StepRule {

    @Override
    public Money step(Money price) {
        return Money.rubles(price.isLessThan(Money.rubles(100_000)) ? 1_000 : 5_000);
    }
}
