package io.hammerhall.springcontext.core.air;

/**
 * Кухня аэропорта: готовит горячее для пассажиров, которые застряли надолго.
 */
public interface Catering {

    /** Накормить пассажиров рейса: {@code SU-20}. */
    void feed(String flight);
}
