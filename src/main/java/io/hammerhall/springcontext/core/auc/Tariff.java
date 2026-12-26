package io.hammerhall.springcontext.core.auc;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Тариф: сколько дом берёт себе с проданной вещи.
 *
 * @param percent сколько процентов от цены
 * @param least   меньше этого не берут, как бы дёшево ни продали
 * @param most    больше этого не берут
 */
public record Tariff(BigDecimal percent, Money least, Money most) {

    public Tariff {
        Objects.requireNonNull(percent, "percent");
        Objects.requireNonNull(least, "least");
        Objects.requireNonNull(most, "most");
    }
}
