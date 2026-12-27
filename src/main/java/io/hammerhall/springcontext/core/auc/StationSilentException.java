package io.hammerhall.springcontext.core.auc;

/** Станция не ответила. */
public class StationSilentException extends RuntimeException {

    /** Гудки с пояснением. */
    public StationSilentException(String message) {
        super(message);
    }
}
