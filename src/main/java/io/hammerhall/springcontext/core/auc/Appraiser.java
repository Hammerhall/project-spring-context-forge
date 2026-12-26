package io.hammerhall.springcontext.core.auc;

/**
 * Эксперт дома: осматривает вещи, которые ему приносят.
 */
public interface Appraiser {

    /** Заключение о вещи: {@code самовар — подлинный}. Не берётся за вещь — ошибка. */
    String appraise(String thing);
}
