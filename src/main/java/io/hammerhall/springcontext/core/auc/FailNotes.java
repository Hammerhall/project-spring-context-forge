package io.hammerhall.springcontext.core.auc;

/**
 * Тетрадь у телефона: как дозванивались.
 */
public interface FailNotes {

    /** Попытка не удалась: которая по счёту, с единицы, и почему. */
    void failed(int attempt, String reason);

    /** Дозвонились: с какой попытки. */
    void answered(int attempt);

    /** Больше не звонят: сколько было попыток. */
    void gaveUp(int attempts);
}
