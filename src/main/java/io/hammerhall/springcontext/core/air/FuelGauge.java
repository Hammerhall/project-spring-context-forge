package io.hammerhall.springcontext.core.air;

/**
 * Проверка топлива: долетит ли борт.
 */
public class FuelGauge {

    private static final int ENOUGH = 12;

    private final Tarmac tarmac;

    public FuelGauge(Tarmac tarmac) {
        this.tarmac = tarmac;
    }

    /** Хватит ли топлива. */
    @OnRecord("топливо")
    public boolean enough(Flight flight) {
        return tarmac.fuel(flight) >= ENOUGH;
    }
}
