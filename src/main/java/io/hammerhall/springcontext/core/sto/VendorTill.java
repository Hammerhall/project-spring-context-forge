package io.hammerhall.springcontext.core.sto;

import java.util.Collections;
import java.util.Objects;

/**
 * Касса от поставщика. Приходит с заводскими настройками: в шапке чека «Магазин», прощания нет, печатает один экземпляр.
 */
public final class VendorTill {

    private String shopName = "Магазин";
    private String farewell = "";
    private int copies = 1;

    /** Что написать в шапке чека. */
    public void setShopName(String shopName) {
        this.shopName = Objects.requireNonNull(shopName, "shopName");
    }

    /** Чем закончить чек. */
    public void setFarewell(String farewell) {
        this.farewell = Objects.requireNonNull(farewell, "farewell");
    }

    /** Сколько экземпляров чека печатать. */
    public void setCopies(int copies) {
        this.copies = copies;
    }

    /** Чек — столько строк, сколько экземпляров: {@code Магазин: 500 ₽}, а с прощанием — {@code Магазин: 500 ₽. Ждём вас}. */
    public String receipt(int rubles) {
        String line = shopName + ": " + rubles + " ₽" + (farewell.isEmpty() ? "" : ". " + farewell);
        return String.join("\n", Collections.nCopies(copies, line));
    }
}
