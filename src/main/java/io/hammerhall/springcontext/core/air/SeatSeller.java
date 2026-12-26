package io.hammerhall.springcontext.core.air;

/**
 * Продавец мест: у него кассы берут место на рейс.
 */
public interface SeatSeller {

    /** Продать место на рейс и назвать его: {@code 7A}. Мест больше нет — {@link IllegalStateException}. */
    String sell(String flight);
}
