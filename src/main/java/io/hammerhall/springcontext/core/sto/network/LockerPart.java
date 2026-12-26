package io.hammerhall.springcontext.core.sto.network;

import io.hammerhall.springcontext.core.sto.LockerDelivery;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.context.annotation.Import;
import org.springframework.core.env.Environment;

/** Часть команды постаматов: магазин, который выбрал слово {@code locker}, кладёт заказы в ячейки. */
@AutoConfiguration
@AutoConfigureOrder(200)
@Import(LockerPart.Yard.class)
public class LockerPart {

    /** Описывает постамат, если магазин выбрал его. */
    static class Yard extends ByWord {

        Yard(Environment shop) {
            super(shop, "locker", LockerDelivery.class);
        }
    }
}
