package io.hammerhall.springcontext.core.sto;

/**
 * Пересчёт остатков.
 */
public final class StockCount {

    public StockCount(AuditTools tools) {
        tools.wake("пересчёт");
    }
}
