package io.hammerhall.springcontext.core.auc;

/**
 * Банк не ответил, курса нет.
 */
public class RateUnavailableException extends RuntimeException {

    /** Почему курса нет. */
    public RateUnavailableException(String message) {
        super(message);
    }
}
