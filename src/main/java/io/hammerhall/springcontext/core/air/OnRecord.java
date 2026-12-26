package io.hammerhall.springcontext.core.air;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Пометка «под протокол»: о каждом вызове этого метода в протоколе должна быть строка.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface OnRecord {

    /** Слово в протокол: {@code разрешена посадка}. */
    String value();
}
