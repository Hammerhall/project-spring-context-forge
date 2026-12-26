package io.hammerhall.springcontext.core.auc.network;

import io.hammerhall.springcontext.core.auc.NetworkGift;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

/**
 * Готовая часть сети: приветствие на экране.
 */
@AutoConfiguration
public class WelcomePart {

    @Bean
    public NetworkGift welcome() {
        return new NetworkGift("приветствие на экране");
    }
}
