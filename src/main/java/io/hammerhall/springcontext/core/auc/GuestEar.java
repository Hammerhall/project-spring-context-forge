package io.hammerhall.springcontext.core.auc;

/** Наушник гостя: шепчут в него цену, а гость на том конце иногда отвечает раньше, чем договорят остальным. */
public interface GuestEar {

    /** Сказать гостю, сколько теперь дают за лот. */
    void say(String guest, String lotNumber, Money price);
}
