package io.hammerhall.springcontext.core.auc;

/**
 * Ночной наряд: по одному звонку объезжает все дома хозяина.
 */
public final class NightWatch {

    private int rounds;

    /** Вызвать наряд. */
    public void call() {
        rounds++;
    }

    /** Сколько раз его вызывали. */
    public int rounds() {
        return rounds;
    }
}
