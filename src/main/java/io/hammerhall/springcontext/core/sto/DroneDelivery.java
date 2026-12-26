package io.hammerhall.springcontext.core.sto;

/** Дрон: заказ летит на балкон. */
public final class DroneDelivery implements Delivery {

    @Override
    public String hand(String order) {
        return order + " улетел на балкон";
    }
}
