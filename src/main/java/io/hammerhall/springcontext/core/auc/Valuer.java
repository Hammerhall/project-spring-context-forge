package io.hammerhall.springcontext.core.auc;

/**
 * Оценщик: пишет письмо, сколько стоит вещь.
 */
public interface Valuer {

    /** Письмо о вещи: {@code самовар: 45 000 ₽}. */
    String letter(String thing);
}
