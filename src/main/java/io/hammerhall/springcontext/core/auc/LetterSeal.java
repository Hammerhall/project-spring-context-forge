package io.hammerhall.springcontext.core.auc;

/**
 * Печать на письмах дома.
 */
public interface LetterSeal {

    /** Запечатать письмо: то же письмо, уже с печатью. */
    String seal(String letter);
}
