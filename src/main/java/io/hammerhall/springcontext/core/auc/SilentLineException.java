package io.hammerhall.springcontext.core.auc;

/**
 * Полминуты гудков, и никто не подошёл.
 */
public class SilentLineException extends RuntimeException {

    /** Гудки с пояснением, о чём хотели спросить. */
    public SilentLineException(String message) {
        super(message);
    }
}
