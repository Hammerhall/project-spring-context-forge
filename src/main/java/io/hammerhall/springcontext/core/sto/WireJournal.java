package io.hammerhall.springcontext.core.sto;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Журнал на проводе: записывает всё, что ему говорят, а когда закрывается, сдаёт исписанный лист в сейф. */
public final class WireJournal implements AutoCloseable {

    private final Wire wire;
    private final List<String> lines = new ArrayList<>();

    /** Подключить журнал; он сразу слушает. */
    public WireJournal(Wire wire) {
        this.wire = Objects.requireNonNull(wire, "wire");
        wire.plugIn("журнал", lines::add);
    }

    /** Закрыть журнал. */
    @Override
    public void close() {
        wire.unplug("журнал");
        wire.say("сейф", String.join("; ", lines));
    }
}
