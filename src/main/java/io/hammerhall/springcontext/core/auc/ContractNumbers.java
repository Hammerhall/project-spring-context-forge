package io.hammerhall.springcontext.core.auc;

/**
 * Счёт договоров: выдаёт номера по порядку, первый — 1.
 */
public class ContractNumbers {

    private int last;

    /** Следующий номер. */
    public synchronized int next() {
        return ++last;
    }

    /** Последний выданный номер; 0 — ещё ни одного. */
    public synchronized int last() {
        return last;
    }
}
