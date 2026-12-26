package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Шаг ставки: на сколько следующая ставка обязана быть выше текущей цены. У каждых торгов он свой.
 *
 * @param step величина шага, больше нуля
 */
public record StepSettings(Money step) {

    public StepSettings {
        Objects.requireNonNull(step, "step");
        if (step.kopecks() == 0) {
            throw new IllegalArgumentException("Шаг ставки не бывает нулевым");
        }
    }
}
