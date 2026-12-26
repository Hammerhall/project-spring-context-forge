package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Кто нужен службе и когда.
 *
 * @param service имя той, кто нужна
 * @param later   {@code true} — не сразу, а только когда понадобится
 */
public record ServiceNeed(String service, boolean later) {

    public ServiceNeed {
        Objects.requireNonNull(service, "service");
    }
}
