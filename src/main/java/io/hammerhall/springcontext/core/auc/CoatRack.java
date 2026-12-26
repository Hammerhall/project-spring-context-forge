package io.hammerhall.springcontext.core.auc;

/**
 * Вешалка гардероба: пальто вешают и забирают.
 */
public class CoatRack {

    private int coats;

    /** Повесить столько пальто. */
    public synchronized void hang(int more) {
        coats += more;
    }

    /** Отдать столько пальто. */
    public synchronized void giveBack(int less) {
        if (less > coats) {
            throw new IllegalStateException("На вешалке " + coats + " пальто, а просят " + less);
        }
        coats -= less;
    }

    /** Сколько пальто на вешалке. */
    public synchronized int coats() {
        return coats;
    }
}
