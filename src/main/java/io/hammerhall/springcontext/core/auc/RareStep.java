package io.hammerhall.springcontext.core.auc;

/**
 * Шаг для редкостей: десятая часть цены, но не меньше десяти тысяч.
 */
public final class RareStep implements StepRule {

    private static final Money LEAST = Money.rubles(10_000);

    @Override
    public Money step(Money price) {
        Money tenth = new Money(price.kopecks() / 10);
        return tenth.isLessThan(LEAST) ? LEAST : tenth;
    }
}
