package io.hammerhall.springcontext.core.sto;

/** Подарочная карта магазина. */
public final class GiftPay implements PayWay {

    @Override
    public String pay(int rubles) {
        return rubles + " ₽ подарочной картой";
    }
}
