package io.hammerhall.springcontext.core.auc;

/**
 * Линия оборвалась посреди разговора.
 */
public class LineBrokenException extends RuntimeException {

    /** Обрыв с пояснением, на чём оборвалось. */
    public LineBrokenException(String message) {
        super(message);
    }
}
