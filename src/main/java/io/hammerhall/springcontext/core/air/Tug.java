package io.hammerhall.springcontext.core.air;

/**
 * Тягач: отталкивает борт от телетрапа.
 */
public interface Tug {

    /** Оттолкнуть борт: {@code SU-20}. */
    void push(String flight);
}
