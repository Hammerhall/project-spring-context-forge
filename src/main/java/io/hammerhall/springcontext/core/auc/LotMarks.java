package io.hammerhall.springcontext.core.auc;

/**
 * Пометки аукциониста: какие лоты сняты с торгов.
 */
public interface LotMarks {

    /** Пометить лот: он снят с торгов. */
    void withdraw(String lotNumber);

    /** Снят ли лот — есть ли на нём пометка. */
    boolean isWithdrawn(String lotNumber);
}
