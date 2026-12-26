package io.hammerhall.springcontext.core.air.ramp;

import io.hammerhall.springcontext.core.air.TimeCap;

/**
 * Топливозаправщик.
 */
public class FuelTruck {

    /** Залить столько литров. Заливать нечего — {@link IllegalArgumentException}. */
    @TimeCap(minutes = 20)
    public int pump(String flight, int litres) {
        if (litres <= 0) {
            throw new IllegalArgumentException(flight + ": заливать нечего");
        }
        return litres;
    }

    /** Что показывает счётчик машины. */
    public int meter() {
        return 9000;
    }
}
