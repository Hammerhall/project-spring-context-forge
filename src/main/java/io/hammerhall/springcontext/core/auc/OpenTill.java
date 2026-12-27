package io.hammerhall.springcontext.core.auc;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Пометка над классом: до какого часа служба работает. По ней сторож гасит свет.
 */
@Documented
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface OpenTill {

    /** Час: {@code 23}. */
    int value();
}
