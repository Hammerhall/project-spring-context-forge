package io.hammerhall.springcontext.core.sto;

/** Способ оплаты. */
public interface PayWay {

    /** Принять деньги и сказать, как их приняли: {@code 500 ₽ наличными}. */
    String pay(int rubles);
}
