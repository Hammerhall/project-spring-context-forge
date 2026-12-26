package io.hammerhall.springcontext.core.auc.network;

import io.hammerhall.springcontext.core.auc.NetworkGift;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

/**
 * Готовая часть сети: оценки посетителей.
 */
@AutoConfiguration
public class RatingPart {

    @Bean
    public NetworkGift rating() {
        return new NetworkGift("оценки посетителей");
    }
}
