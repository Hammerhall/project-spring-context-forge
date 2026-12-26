package io.hammerhall.springcontext.core.sto;

/** Обход холодильников в зале. */
@FunctionalInterface
public interface FridgeRound {

    /**
     * Обойти все и записать, что показали термометры.
     *
     * @return самая высокая температура, в градусах
     */
    int walk();
}
