package io.hammerhall.springcontext.core.air;

import java.time.Duration;

/**
 * Замеры на трапе: по ним решают, хватает ли у самолёта одного трапа.
 */
public interface WalkTimer {

    /** Пассажир шёл по трапу столько. */
    void took(Duration time);
}
