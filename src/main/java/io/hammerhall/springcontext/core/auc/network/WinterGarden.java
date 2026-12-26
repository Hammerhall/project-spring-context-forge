package io.hammerhall.springcontext.core.auc.network;

import io.hammerhall.springcontext.core.auc.AuctionRoom;
import io.hammerhall.springcontext.core.auc.Money;
import io.hammerhall.springcontext.core.auc.RoomKeys;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.context.annotation.Bean;
import org.springframework.core.Ordered;

/**
 * Готовая часть сети: зимний сад. Ставят его под конец, когда дом уже построен, а торгуют в нём по своим правилам.
 */
@AutoConfiguration
@AutoConfigureOrder(Ordered.LOWEST_PRECEDENCE - 100)
public class WinterGarden {

    /** Зал под пальмами. */
    @Bean("Зимний сад")
    public AuctionRoom garden(RoomKeys keys) {
        return new AuctionRoom("Зимний сад", 24, Money.rubles(100), keys);
    }
}
