package io.hammerhall.springcontext.core.auc.counter;

import io.hammerhall.springcontext.core.auc.OffRecord;

/**
 * Возит коробки по их числу. Записка покупателя — тоже дело личное.
 */
public class BoxDelivery implements Delivery<Integer> {

    @Override
    public String carry(String address, Integer parcel, @OffRecord String note) {
        return "Коробок: " + parcel;
    }
}
