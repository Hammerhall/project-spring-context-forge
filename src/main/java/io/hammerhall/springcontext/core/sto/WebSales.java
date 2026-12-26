package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/** Продажи на сайте: каждая — строкой на листе, доставка — в той же сумме. */
public class WebSales {

    private final SoldLog log;

    public WebSales(SoldLog log) {
        this.log = Objects.requireNonNull(log, "log");
    }

    /** Продать с доставкой; на листе — {@code сайт: чайник, 1100 ₽}, если чайник стоит 900 ₽, а доставка — 200 ₽. */
    public void order(String goods, int rubles, int delivery) {
        log.write("сайт: " + goods + ", " + (rubles + delivery) + " ₽");
    }
}
