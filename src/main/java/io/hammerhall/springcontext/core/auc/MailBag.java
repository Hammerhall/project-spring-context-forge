package io.hammerhall.springcontext.core.auc;

/** Сумка почтальона: что положили, то и донесут. */
public interface MailBag {

    /** Отнести письмо покупателю. Метод не возвращается, пока письмо не вручили. */
    void deliver(String buyer, String text);
}
