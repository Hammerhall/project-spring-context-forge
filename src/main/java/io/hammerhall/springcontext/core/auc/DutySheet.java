package io.hammerhall.springcontext.core.auc;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/** Лист дежурных: висит у входа, и гости обращаются к дежурным по нему. */
public final class DutySheet {

    private final List<Officer> officers = new CopyOnWriteArrayList<>();

    /** Вписать дежурного. */
    public void enter(Officer officer) {
        officers.add(Objects.requireNonNull(officer, "officer"));
    }

    /** Все, кого вписали, по порядку. */
    public List<Officer> onDuty() {
        return List.copyOf(officers);
    }
}
