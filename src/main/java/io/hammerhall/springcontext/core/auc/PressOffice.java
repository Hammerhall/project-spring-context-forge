package io.hammerhall.springcontext.core.auc;

/**
 * Пресс-служба дома: рассказывает газетам о громких продажах.
 */
public interface PressOffice {

    /** Есть новость: лот ушёл за эту цену. */
    void news(Money price);
}
