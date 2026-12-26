package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/** Продажи в зале: каждая — строкой на листе. */
public class HallSales {

    private final SoldLog log;

    public HallSales(SoldLog log) {
        this.log = Objects.requireNonNull(log, "log");
    }

    /** Продать; на листе — {@code зал: чайник, 900 ₽}. */
    public void sell(String goods, int rubles) {
        log.write("зал: " + goods + ", " + rubles + " ₽");
    }
}
