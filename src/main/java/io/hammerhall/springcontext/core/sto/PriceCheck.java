package io.hammerhall.springcontext.core.sto;

/**
 * Сверка ценников.
 */
public final class PriceCheck {

    public PriceCheck(AuditTools tools) {
        tools.wake("ценники");
    }
}
