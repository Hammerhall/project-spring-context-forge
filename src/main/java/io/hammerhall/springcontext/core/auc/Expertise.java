package io.hammerhall.springcontext.core.auc;

/**
 * Экспертиза: заключение о лоте перед торгами.
 */
public interface Expertise {

    /** Заключение: {@code лот L-101 осмотрен}. */
    String verdict(Lot lot);
}
