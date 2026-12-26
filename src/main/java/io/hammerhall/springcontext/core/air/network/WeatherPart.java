package io.hammerhall.springcontext.core.air.network;

import io.hammerhall.springcontext.core.air.Forecast;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

/**
 * Готовая часть, которую сеть раздаёт приложениям всех своих аэропортов: общая метеосводка — одна на всю область.
 */
@AutoConfiguration
public class WeatherPart {

    @Bean
    public Forecast regionForecast() {
        return () -> "по области переменная облачность";
    }
}
