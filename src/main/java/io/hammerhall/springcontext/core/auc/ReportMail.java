package io.hammerhall.springcontext.core.auc;

/**
 * Почта, которой уходит отчёт хозяину дома.
 */
public final class ReportMail {

    private int sent;

    /** Отправить отчёт. */
    public synchronized void send() {
        sent++;
    }

    /** Сколько отчётов ушло. */
    public synchronized int sent() {
        return sent;
    }
}
