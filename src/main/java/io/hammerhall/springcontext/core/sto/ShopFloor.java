package io.hammerhall.springcontext.core.sto;

/**
 * Торговый зал: принимает вещи обратно на вешалку.
 */
public interface ShopFloor {

    /** Вернуть вещь в зал: теперь её может купить любой. */
    void putBack(String thing);
}
