package io.hammerhall.springcontext.core.auc;

/** Летопись дома: книга, в которую пишут чернилами. */
@FunctionalInterface
public interface HouseChronicle {

    /** Записать строку. */
    void write(String line);
}
