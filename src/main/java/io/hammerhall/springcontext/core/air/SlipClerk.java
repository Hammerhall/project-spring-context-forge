package io.hammerhall.springcontext.core.air;

/**
 * Печатник: касса отдаёт ему квитанции.
 */
public interface SlipClerk {

    /** Взять у кассы квитанцию пассажира, который заплатил. */
    void take(String slip);
}
