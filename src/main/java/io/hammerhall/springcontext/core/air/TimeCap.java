package io.hammerhall.springcontext.core.air;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Метка «не дольше»: сколько минут может идти работа. Ставят её над службой или над одним её методом.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD})
public @interface TimeCap {

    /** Сколько минут. */
    int minutes();
}
