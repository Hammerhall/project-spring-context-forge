package io.hammerhall.springcontext.core.auc;

/**
 * Бригада за кулисами: носит вещи со склада в зал.
 */
public interface BackstageCrew {

    /** Отнести лот в зал. Ответ — чем кончилось. */
    Handover carry(String lot, String hall);
}
