package io.hammerhall.springcontext.core.sto;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Вывеска над интерфейсом: это отдел магазина. */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface DeptSign {

    /** Имя отдела: {@code зонты}. */
    String value();
}
