package io.hammerhall.springcontext.core.auc;

/**
 * Правка молотка: одна мелочь, которую хотят в нём поменять.
 */
@FunctionalInterface
public interface GavelTouch {

    /** Поправить молоток, пока мастер его не собрал. */
    void apply(GavelMaker maker);
}
