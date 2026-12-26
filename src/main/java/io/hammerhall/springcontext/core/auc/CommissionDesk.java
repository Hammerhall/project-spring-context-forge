package io.hammerhall.springcontext.core.auc;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Касса дома: считает комиссию с проданной вещи.
 */
public final class CommissionDesk {

    private final Commission commission;

    public CommissionDesk(Commission commission) {
        this.commission = Objects.requireNonNull(commission, "commission");
    }

    /** Комиссия с этой цены — до копейки: при {@code 12.5} процента с 18 000 ₽ — 2 250 ₽. */
    public Money fee(Money price) {
        return new Money(new BigDecimal(price.kopecks()).multiply(commission.percent())
                .divide(BigDecimal.valueOf(100), 0, RoundingMode.HALF_UP).longValueExact());
    }
}
