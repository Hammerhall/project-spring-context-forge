package io.hammerhall.springcontext.core.auc.network;

import io.hammerhall.springcontext.core.auc.NetworkGift;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

/**
 * Готовая часть сети: рассылка гостям.
 */
@AutoConfiguration
public class MailingPart {

    @Bean
    public NetworkGift mailing() {
        return new NetworkGift("рассылка гостям");
    }
}
