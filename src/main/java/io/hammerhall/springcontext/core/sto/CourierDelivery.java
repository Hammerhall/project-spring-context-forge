package io.hammerhall.springcontext.core.sto;

/** Курьер: заказ везут домой. */
public final class CourierDelivery implements Delivery {

    @Override
    public String hand(String order) {
        return order + " уехал с курьером";
    }
}
