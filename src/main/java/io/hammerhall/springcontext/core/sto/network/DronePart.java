package io.hammerhall.springcontext.core.sto.network;

import io.hammerhall.springcontext.core.sto.DroneDelivery;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.context.annotation.Import;
import org.springframework.core.env.Environment;

/** Часть команды дронов: магазин, который выбрал слово {@code drone}, доставляет дронами. */
@AutoConfiguration
@AutoConfigureOrder(100)
@Import(DronePart.Hangar.class)
public class DronePart {

    /** Описывает дрон, если магазин выбрал его. */
    static class Hangar extends ByWord {

        Hangar(Environment shop) {
            super(shop, "drone", DroneDelivery.class);
        }
    }
}
