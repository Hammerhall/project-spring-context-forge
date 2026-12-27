package io.hammerhall.springcontext.core.sto;

/** Ошибка магазина: с банком не вышло. Внутри — то, что сказала программа банка. */
public class BankTrouble extends ShopTrouble {

    public BankTrouble(Throwable cause) {
        super("С банком не вышло", cause);
    }
}
