package io.hammerhall.springcontext.core.sto;

/** Служба, в которую звонят с вопросом. */
public interface PhoneLine {

    /** Ответ на вопрос. */
    String answer(String question);
}
