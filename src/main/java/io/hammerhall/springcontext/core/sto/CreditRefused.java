package io.hammerhall.springcontext.core.sto;

/** Банк отказал в рассрочке. */
public class CreditRefused extends RuntimeException {

    public CreditRefused(String message) {
        super(message);
    }

    public CreditRefused(String message, Throwable cause) {
        super(message, cause);
    }
}
