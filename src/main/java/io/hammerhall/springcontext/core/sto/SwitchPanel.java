package io.hammerhall.springcontext.core.sto;

/**
 * Щиток сети: какие новшества где включены. Щёлкают на нём из конторы, в любую минуту.
 */
@FunctionalInterface
public interface SwitchPanel {

    /** Включено ли это в филиале сейчас. О чём щиток не знает, то выключено. */
    boolean isOn(String name, String branch);
}
