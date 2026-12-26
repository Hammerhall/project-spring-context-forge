package io.hammerhall.springcontext.core.auc;

/**
 * Страховщик на том конце провода.
 */
public interface Insurer {

    /** Застраховать вещь: номер полиса. Не вышло — ошибка, и в ней сказано почему. */
    String insure(String lotNumber);
}
