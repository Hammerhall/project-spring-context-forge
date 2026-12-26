package io.hammerhall.springcontext.core.air.network;

import io.hammerhall.springcontext.core.air.Beacon;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.context.annotation.Bean;

/**
 * Готовая часть одного поставщика: маяк «Север».
 */
@AutoConfiguration
@AutoConfigureOrder(10)
public class BeaconPart {

    @Bean
    public Beacon northBeacon() {
        return new Beacon("Север");
    }
}
