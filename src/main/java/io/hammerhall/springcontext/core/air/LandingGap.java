package io.hammerhall.springcontext.core.air;

/**
 * Интервал посадки: сколько ждать после одного самолёта, прежде чем сажать следующий.
 */
public interface LandingGap {

    /** Интервал, минуты. */
    int minutes();
}
