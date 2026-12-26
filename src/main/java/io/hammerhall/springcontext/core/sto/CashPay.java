package io.hammerhall.springcontext.core.sto;

/** Наличные. */
public final class CashPay implements PayWay {

    @Override
    public String pay(int rubles) {
        return rubles + " ₽ наличными";
    }
}
