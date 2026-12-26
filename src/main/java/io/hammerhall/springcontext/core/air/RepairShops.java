package io.hammerhall.springcontext.core.air;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeSet;

/**
 * Мастерские аэропорта: кому отдать борт и когда ждать его обратно.
 */
public final class RepairShops {

    private final Map<String, RepairShop> shops;

    /** @param shops мастерские: имя → договор с ним */
    public RepairShops(Map<String, RepairShop> shops) {
        this.shops = Map.copyOf(shops);
    }

    /** Имена мастерских. */
    public Set<String> names() {
        return new TreeSet<>(shops.keySet());
    }

    /** Когда вернётся борт, который отдали в это время. */
    public LocalDateTime back(String shop, LocalDateTime given) {
        return given.plus(find(shop).term());
    }

    /** Сколько бортов мастерская берёт сразу. */
    public int places(String shop) {
        return find(shop).places();
    }

    private RepairShop find(String name) {
        RepairShop shop = shops.get(name);
        if (shop == null) {
            throw new NoSuchElementException("Такой мастерской нет: " + name);
        }
        return shop;
    }
}
