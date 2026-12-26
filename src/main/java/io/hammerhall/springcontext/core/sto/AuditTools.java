package io.hammerhall.springcontext.core.sto;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Щиток инвентаризации: помнит, какие службы проснулись.
 */
public final class AuditTools {

    private final List<String> awake = new ArrayList<>();

    /** Служба проснулась — говорит об этом сама. */
    public synchronized void wake(String service) {
        awake.add(Objects.requireNonNull(service, "service"));
    }

    /** Кто проснулся, по порядку. */
    public synchronized List<String> awake() {
        return List.copyOf(awake);
    }
}
