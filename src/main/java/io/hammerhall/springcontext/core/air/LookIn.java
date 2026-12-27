package io.hammerhall.springcontext.core.air;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Метка над методом справочника: где искать ответ. */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface LookIn {

    /** Полка: {@code airports}. */
    String value();
}
