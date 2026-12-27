package io.hammerhall.springcontext.core.air;

/**
 * Ограничение дня: туман, ремонт полосы, запрет ночных рейсов.
 */
public interface FlightBan {

    /** Касается ли оно этого рейса. */
    boolean stops(String flight);

    /** Что случилось: {@code туман}. */
    String why();
}
