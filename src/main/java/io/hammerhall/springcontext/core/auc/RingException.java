package io.hammerhall.springcontext.core.auc;

import java.util.Collection;
import java.util.SortedSet;
import java.util.TreeSet;

/** Службы ждут друг друга по кругу, и дом с ними не поднимется. */
public final class RingException extends RuntimeException {

    private final transient SortedSet<String> names;

    /** Кто стоит в кругу; кругов несколько — все, кто стоит в каком-нибудь из них. */
    public RingException(Collection<String> names) {
        super("Ждут друг друга по кругу: " + String.join(", ", new TreeSet<>(names)));
        this.names = new TreeSet<>(names);
    }

    public SortedSet<String> names() {
        return names;
    }
}
