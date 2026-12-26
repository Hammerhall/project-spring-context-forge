package io.hammerhall.springcontext.core.sto;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Журнал касаний: к чему и когда подходили у витрины.
 */
public final class TouchLog {

    private final List<String> touches = new ArrayList<>();

    /** Записать касание: что именно сделали — {@code weigh}. */
    public synchronized void touched(String how) {
        touches.add(Objects.requireNonNull(how, "how"));
    }

    /** Все касания, по порядку. */
    public synchronized List<String> touches() {
        return List.copyOf(touches);
    }
}
