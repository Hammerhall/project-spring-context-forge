package io.hammerhall.springcontext.core.air;

/**
 * Комната отдыха в аэропорту.
 */
public interface RestLounge {

    /** Гость садится в кресло и сидит, сколько захочет. Возвращается, когда он встал, с его словами на прощание. */
    String rest(String guest);
}
