package io.hammerhall.springcontext.core.sto;

/** Сделки нет: внутри неё что-то сорвалось. */
public class DealTorn extends RuntimeException {

    /** @param cause что сорвалось */
    public DealTorn(Throwable cause) {
        super("Сделка сорвалась: " + cause, cause);
    }
}
