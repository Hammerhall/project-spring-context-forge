package io.hammerhall.springcontext.core.air.network;

import io.hammerhall.springcontext.core.air.ApronLights;
import io.hammerhall.springcontext.core.air.StairsPlace;
import org.springframework.beans.factory.ListableBeanFactory;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.ImportBeanDefinitionRegistrar;
import org.springframework.core.type.AnnotationMetadata;

/**
 * Готовая часть, которую сеть раздаёт приложениям всех своих аэропортов: перрон. Приносит огни, а если место для трапа
 * никто не занял — и его.
 */
@AutoConfiguration
@Import(ApronPart.FarCorner.class)
public class ApronPart {

    @Bean
    public ApronLights apronLights() {
        return new ApronLights(40);
    }

    /** Запасное место для трапа: описывают, только если к этому часу никто другого не описал. */
    static class FarCorner implements ImportBeanDefinitionRegistrar {

        @Override
        public void registerBeanDefinitions(AnnotationMetadata part, BeanDefinitionRegistry airport) {
            if (((ListableBeanFactory) airport).getBeanNamesForType(StairsPlace.class, true, false).length == 0) {
                airport.registerBeanDefinition("farCorner", new RootBeanDefinition(StairsPlace.class,
                        () -> new StairsPlace("в дальнем углу перрона")));
            }
        }
    }
}
