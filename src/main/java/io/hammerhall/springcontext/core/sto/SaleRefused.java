package io.hammerhall.springcontext.core.sto;

/** Касса эту покупку не берёт: ни одной строки чека не напечатано. */
public class SaleRefused extends RuntimeException {

    public SaleRefused(String message) {
        super(message);
    }
}
