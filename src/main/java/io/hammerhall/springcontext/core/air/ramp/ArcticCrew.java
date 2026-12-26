package io.hammerhall.springcontext.core.air.ramp;

/**
 * Полярная бригада.
 */
public class ArcticCrew extends WinterCrew {

    @Override
    public String chocks(String flight) {
        return flight + ": колодки вмёрзли";
    }
}
