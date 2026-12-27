package io.hammerhall.springcontext.core.air;

import java.time.Instant;
import java.util.Set;

/**
 * Запись о том, как при запуске собирали одну службу.
 *
 * @param service имя службы
 * @param from    когда начали
 * @param to      когда она была готова
 * @param needs   имена тех, кто ей понадобился
 */
public record Assembly(String service, Instant from, Instant to, Set<String> needs) {

    public Assembly {
        needs = Set.copyOf(needs);
    }
}
