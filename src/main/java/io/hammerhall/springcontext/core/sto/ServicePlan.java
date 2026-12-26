package io.hammerhall.springcontext.core.sto;

import java.util.List;
import java.util.Objects;

/**
 * Описание службы.
 *
 * @param name  имя
 * @param needs кто ей нужен, в том порядке, в каком она их просит
 */
public record ServicePlan(String name, List<ServiceNeed> needs) {

    public ServicePlan {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(needs, "needs");
    }
}
