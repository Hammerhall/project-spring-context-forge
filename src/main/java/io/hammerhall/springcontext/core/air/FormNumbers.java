package io.hammerhall.springcontext.core.air;

/**
 * Счёт бланков: каждый следующий номер — на единицу больше. Счёт не начинают заново ни с утра, ни после отпуска.
 */
public final class FormNumbers {

    private int last;

    /**
     * @param last последний номер, который уже выдали
     */
    public FormNumbers(int last) {
        this.last = last;
    }

    /** Следующий номер. */
    public synchronized int next() {
        return ++last;
    }

    /** Последний выданный номер. */
    public synchronized int last() {
        return last;
    }
}
