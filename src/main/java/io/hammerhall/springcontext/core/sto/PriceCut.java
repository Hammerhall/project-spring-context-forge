package io.hammerhall.springcontext.core.sto;

/** Уценка: всё, что залежалось в магазине, дешевеет на десятую часть. */
@FunctionalInterface
public interface PriceCut {

    /**
     * Уценить. Новые цены появляются все разом, в самом конце; до этого в магазине прежние.
     *
     * @throws RuntimeException уценка сорвалась, цены остались прежними
     */
    void apply();
}
