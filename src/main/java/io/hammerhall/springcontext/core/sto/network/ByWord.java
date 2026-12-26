package io.hammerhall.springcontext.core.sto.network;

import io.hammerhall.springcontext.core.sto.Delivery;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.context.annotation.ImportBeanDefinitionRegistrar;
import org.springframework.core.env.Environment;
import org.springframework.core.type.AnnotationMetadata;

/** Описывает способ доставки, если магазин выбрал его слово. */
abstract class ByWord implements ImportBeanDefinitionRegistrar {

    private final Environment shop;
    private final String word;
    private final Class<? extends Delivery> way;

    ByWord(Environment shop, String word, Class<? extends Delivery> way) {
        this.shop = shop;
        this.word = word;
        this.way = way;
    }

    @Override
    public void registerBeanDefinitions(AnnotationMetadata part, BeanDefinitionRegistry beans) {
        if (word.equals(shop.getProperty("delivery.way"))) {
            RootBeanDefinition delivery = new RootBeanDefinition(way);
            delivery.setTargetType(Delivery.class);
            beans.registerBeanDefinition(word, delivery);
        }
    }
}
