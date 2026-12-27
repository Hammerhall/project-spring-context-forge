package io.hammerhall.springcontext.core.air;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Метка над методом службы: за сколько он обязан управиться.
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Within {

    /** Срок: {@code 10m}, или ссылка на настройку, где он записан: {@code ${limits.fare}}. */
    String value();
}
