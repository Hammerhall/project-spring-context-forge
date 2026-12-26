package io.hammerhall.springcontext.core.air.ramp;

/**
 * Ночная бригада: работает при фонарях.
 */
public class NightCrew extends GroundCrew {

    /** Осветить стоянку. */
    public String lights(String flight) {
        return flight + ": светло";
    }

    @Override
    public String deice(String flight) {
        return flight + ": льда нет, проверили с фонарём";
    }
}
