package io.hammerhall.springcontext.core.sto.barcode;

import java.util.Objects;

/** Набор для штрихкодов. */
public class BarcodeKit {

    private final String shop;

    /** @param shop чьи это штрихкоды */
    public BarcodeKit(String shop) {
        this.shop = Objects.requireNonNull(shop, "shop");
    }

    /** Штрихкод для товара: {@code |Кременъ|4607|}. */
    public String draw(String number) {
        return "|" + shop + "|" + number + "|";
    }
}
