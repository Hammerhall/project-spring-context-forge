package io.hammerhall.springcontext.core.air;

/**
 * Дверь для опоздавших: стойка уже закрыта, а самолёт ещё здесь.
 */
public interface LateGate {

    /** Посадить опоздавшего. Он уже сидит в этом рейсе — {@link IllegalStateException}. */
    void lastCall(String flight, String passenger);
}
