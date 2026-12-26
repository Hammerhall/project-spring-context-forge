package io.hammerhall.springcontext.core.sto;

/** Касса на входе. Есть в магазине любого размера. */
public final class FrontTill {

    /** Пробить покупку: {@code чек на 500 ₽}. */
    public String sell(int rubles) {
        return "чек на " + rubles + " ₽";
    }
}
