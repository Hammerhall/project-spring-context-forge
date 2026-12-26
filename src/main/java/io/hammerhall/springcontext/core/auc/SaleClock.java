package io.hammerhall.springcontext.core.auc;

/**
 * Часы на стене зала: идут, пока идут торги.
 */
public interface SaleClock {

    /** Торги начались: часы пошли. */
    void begin();

    /** Торги закончились: часы встали. */
    void end();
}
