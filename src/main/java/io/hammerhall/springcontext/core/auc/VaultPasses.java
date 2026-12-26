package io.hammerhall.springcontext.core.auc;

/**
 * Пропуска в хранилище.
 */
public interface VaultPasses {

    /** Есть ли у этого человека пропуск. */
    boolean allows(String who);
}
