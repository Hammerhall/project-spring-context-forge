package io.hammerhall.springcontext.core.auc;

/**
 * Касса дома: списывает деньги с карты покупателя — или только делает вид.
 */
@FunctionalInterface
public interface PayDesk {

    /** Настоящие ли деньги она спишет. */
    boolean realMoney();
}
