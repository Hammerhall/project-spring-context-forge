package io.hammerhall.springcontext.core.air.ramp;

import io.hammerhall.springcontext.core.air.TimeCap;

/**
 * Зимняя бригада: по снегу всё дольше.
 */
@TimeCap(minutes = 5)
public class WinterCrew extends GroundCrew {

    /** Прогреть салон. */
    public String heat(String flight) {
        return flight + ": в салоне тепло";
    }

    /** Дать пилоту отмашку. */
    @TimeCap(minutes = 1)
    public String signal(String flight) {
        return flight + ": путь свободен";
    }

    @Override
    @TimeCap(minutes = 15)
    public String tow(String flight) {
        return flight + ": у полосы, ехали по снегу";
    }
}
