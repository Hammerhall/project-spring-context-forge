package io.hammerhall.springcontext.core.sto;

import java.util.List;

/**
 * Указатель отделов на лестнице.
 */
public final class StairSign {

    private final List<String> departments;

    public StairSign(List<String> departments) {
        this.departments = List.copyOf(departments);
    }

    /** Отделы сверху вниз. */
    public List<String> departments() {
        return departments;
    }
}
