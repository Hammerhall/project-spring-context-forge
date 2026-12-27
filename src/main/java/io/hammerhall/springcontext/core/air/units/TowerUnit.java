package io.hammerhall.springcontext.core.air.units;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Пометка службы, которая работает в отделе «вышка». */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Unit("вышка")
public @interface TowerUnit {
}
