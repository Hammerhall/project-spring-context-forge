package io.hammerhall.springcontext.core.air.ramp;

import io.hammerhall.springcontext.core.air.TimeCap;

/**
 * Дневная бригада.
 */
@TimeCap(minutes = 1)
public class GroundCrew {

    /** Поставить колодки. */
    public String chocks(String flight) {
        return flight + ": колодки стоят";
    }

    /** Отбуксировать к полосе. */
    @TimeCap(minutes = 2)
    public String tow(String flight) {
        return flight + ": у полосы";
    }

    /** Убрать лёд с крыльев. */
    @TimeCap(minutes = 60)
    public String deice(String flight) {
        return flight + ": льда нет";
    }
}
