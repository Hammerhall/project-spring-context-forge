package io.hammerhall.springcontext.core.sto;

/** Самовывоз: заказ ждёт покупателя в магазине. */
public final class PickupDelivery implements Delivery {

    @Override
    public String hand(String order) {
        return order + " ждёт в магазине";
    }
}
