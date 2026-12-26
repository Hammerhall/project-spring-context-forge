package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Отчёт о недостаче: без пересчёта его не составить.
 */
public final class ShortageReport {

    private final StockCount count;

    public ShortageReport(AuditTools tools, StockCount count) {
        this.count = Objects.requireNonNull(count, "count");
        tools.wake("недостача");
    }

    /** Пересчёт, по которому составлен отчёт. */
    public StockCount count() {
        return count;
    }
}
