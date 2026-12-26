package io.hammerhall.springcontext.core.sto;

/** Банковская карта. */
public final class CardPay implements PayWay {

    @Override
    public String pay(int rubles) {
        return rubles + " ₽ банковской картой";
    }
}
