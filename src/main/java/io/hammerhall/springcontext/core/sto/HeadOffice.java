package io.hammerhall.springcontext.core.sto;

/** Контора: знает ответы на все вопросы о товаре. */
public interface HeadOffice {

    /** Спросить контору: {@code сколько зонтов размера 3}. */
    String answer(String question);
}
