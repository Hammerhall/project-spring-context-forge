package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/** Ящик на складе. */
public class Crate {

    private final String goods;

    /** @param goods что внутри: {@code апельсины} */
    public Crate(String goods) {
        this.goods = Objects.requireNonNull(goods, "goods");
    }

    /** Что внутри. */
    public String goods() {
        return goods;
    }
}
