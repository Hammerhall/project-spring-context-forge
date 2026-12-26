package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/** Стол доставки: считает, сколько взять с покупателя за курьера. */
public final class CourierDesk {

    private final CourierFee fee;

    public CourierDesk(CourierFee fee) {
        this.fee = Objects.requireNonNull(fee, "fee");
    }

    /** Цена доставки для покупки на такую сумму. */
    public int charge(int basket) {
        return basket >= fee.freeFrom() ? 0 : fee.price();
    }
}
