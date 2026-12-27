package io.hammerhall.springcontext.core.sto;

/**
 * Заявка покупателя: с чем он пришёл к столу заявок.
 */
public interface Claim {

    /** Номер чека. */
    int receipt();
}
