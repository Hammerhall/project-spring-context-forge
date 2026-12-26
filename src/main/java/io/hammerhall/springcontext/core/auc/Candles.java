package io.hammerhall.springcontext.core.auc;

/**
 * Свечи в зале торгов.
 */
public interface Candles {

    /** Зажечь все свечи. Если они не загорелись — ошибка. */
    void light();
}
