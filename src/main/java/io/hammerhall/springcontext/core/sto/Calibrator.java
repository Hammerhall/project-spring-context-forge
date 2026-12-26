package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/** Калибровщик: ходит к весам, которые умеет калибровать. */
public final class Calibrator {

    private final BenchScales scales;

    public Calibrator(BenchScales scales) {
        this.scales = Objects.requireNonNull(scales, "scales");
    }

    /** Откалибровать свои весы; ответ — какая это калибровка по счёту. */
    public int visit() {
        return scales.calibrate();
    }
}
