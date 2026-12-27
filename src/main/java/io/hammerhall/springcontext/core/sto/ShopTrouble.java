package io.hammerhall.springcontext.core.sto;

/** Ошибка магазина. Все свои ошибки в «Кремене» — её наследницы. */
public class ShopTrouble extends RuntimeException {

    public ShopTrouble(String message) {
        super(message);
    }

    public ShopTrouble(String message, Throwable cause) {
        super(message, cause);
    }
}
