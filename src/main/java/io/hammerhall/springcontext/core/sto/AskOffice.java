package io.hammerhall.springcontext.core.sto;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** Метка над методом отдела: о чём спросить контору. */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface AskOffice {

    /** Вопрос; {@code {0}}, {@code {1}} — места для доводов метода: {@code сколько {0} размера {1}}. */
    String value();
}
