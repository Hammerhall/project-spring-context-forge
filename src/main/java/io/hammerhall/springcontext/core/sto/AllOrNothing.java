package io.hammerhall.springcontext.core.sto;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Метка: всё, что сделано внутри, — одна сделка. */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface AllOrNothing {

    /** Своя сделка, даже если вызвали изнутри другой. */
    boolean own() default false;
}
