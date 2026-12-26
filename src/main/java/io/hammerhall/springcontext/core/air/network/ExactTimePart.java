package io.hammerhall.springcontext.core.air.network;

import io.hammerhall.springcontext.core.air.AirportClock;
import io.hammerhall.springcontext.core.air.SystemAirportClock;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

/**
 * Готовая часть, которую сеть раздаёт приложениям всех своих аэропортов: точное время.
 */
@AutoConfiguration
public class ExactTimePart {

    @Bean
    public AirportClock exactTime() {
        return new SystemAirportClock();
    }
}
