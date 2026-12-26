package io.hammerhall.springcontext.core.auc;

/** Почта после торгов: покупателям пишут, что и за сколько они купили, остальным — спасибо. */
public interface AfterSaleMail {

    /** Отнести письмо. Метод не возвращается, пока письмо не вручили. */
    void deliver(String letter);
}
