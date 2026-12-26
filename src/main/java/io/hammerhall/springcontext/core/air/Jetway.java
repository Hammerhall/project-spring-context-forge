package io.hammerhall.springcontext.core.air;

/**
 * Телескопический трап: по нему пассажир идёт от выхода до своего места.
 */
public class Jetway {

    private final Cabin cabin;

    public Jetway(Cabin cabin) {
        this.cabin = cabin;
    }

    /** Пройти по трапу; ответ — место в салоне. */
    public String walk(String passenger) {
        return cabin.seat(passenger);
    }
}
