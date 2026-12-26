package io.hammerhall.springcontext.core.sto;

/** Постамат: заказ лежит в ячейке у подъезда. */
public final class LockerDelivery implements Delivery {

    @Override
    public String hand(String order) {
        return order + " лежит в ячейке";
    }
}
