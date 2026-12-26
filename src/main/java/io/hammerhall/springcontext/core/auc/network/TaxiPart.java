package io.hammerhall.springcontext.core.auc.network;

import io.hammerhall.springcontext.core.auc.NetworkGift;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

/**
 * Готовая часть сети: вызов такси.
 */
@AutoConfiguration
public class TaxiPart {

    @Bean
    public NetworkGift taxi() {
        return new NetworkGift("вызов такси");
    }
}
