package io.hammerhall.springcontext.core.sto;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Метка: служба стоит на этом этаже. */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface OnFloor {

    /** Этаж: {@code stock}. */
    String value();
}
