package io.hammerhall.springcontext.core.air.network;

import io.hammerhall.springcontext.core.air.Beacon;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.context.annotation.Bean;

/**
 * Готовая часть другого поставщика: мачта, на которой стоит маяк «Холм». Класс поставщик наружу не показывает:
 * аэропорт знает, что маяк есть, а чей он — нет.
 */
@AutoConfiguration
@AutoConfigureOrder(500)
class RadioMastPart {

    @Bean
    public Beacon hillBeacon() {
        return new Beacon("Холм");
    }
}
