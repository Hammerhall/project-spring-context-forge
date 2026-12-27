package io.hammerhall.springcontext.core.air.units;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Пометка службы: в каком отделе аэропорта она работает. */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Unit {

    /** Отдел. */
    String value() default "не указан";
}
