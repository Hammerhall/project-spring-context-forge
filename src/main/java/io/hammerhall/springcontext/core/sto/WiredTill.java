package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/** Касса на проводе: о том, что открылась и закрылась, говорит журналу. */
public final class WiredTill implements AutoCloseable {

    private final Wire wire;
    private final String name;

    /** Поставить кассу; она сразу открыта. */
    public WiredTill(Wire wire, String name) {
        this.wire = Objects.requireNonNull(wire, "wire");
        this.name = Objects.requireNonNull(name, "name");
        wire.say("журнал", name + ": открылись");
    }

    /** Закрыть кассу. */
    @Override
    public void close() {
        wire.say("журнал", name + ": закрылись");
    }
}
