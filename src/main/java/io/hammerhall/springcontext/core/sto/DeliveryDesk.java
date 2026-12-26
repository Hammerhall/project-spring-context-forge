package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/** Доставка: берёт товар со склада и везёт покупателю. */
public final class DeliveryDesk {

    private final Warehouse warehouse;

    public DeliveryDesk(Warehouse warehouse) {
        this.warehouse = Objects.requireNonNull(warehouse, "warehouse");
    }

    /** Отвезти одну штуку: {@code самовар → Садовая, 4}. */
    public String send(String goods, String address) {
        warehouse.take(goods);
        return goods + " → " + address;
    }
}
