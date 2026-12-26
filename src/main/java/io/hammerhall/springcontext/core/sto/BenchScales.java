package io.hammerhall.springcontext.core.sto;

/** Весы на прилавок, которые сеть ставит магазинам. Их время от времени калибруют. */
public final class BenchScales implements Scales {

    private final int maxKg;
    private int calibrations;

    /** @param maxKg самый тяжёлый груз, в килограммах */
    public BenchScales(int maxKg) {
        this.maxKg = maxKg;
    }

    @Override
    public int maxKg() {
        return maxKg;
    }

    /** Откалибровать; ответ — какая это калибровка по счёту. */
    public synchronized int calibrate() {
        return ++calibrations;
    }

    /** Сколько раз их калибровали. */
    public synchronized int calibrations() {
        return calibrations;
    }
}
