package io.hammerhall.springcontext.core.sto;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Сейф на проводе: пока открыт, принимает листы; закрытый — только хранит. */
public final class WireSafe implements AutoCloseable {

    private final Wire wire;
    private final List<String> sheets = new ArrayList<>();

    /** Подключить сейф; он сразу открыт. */
    public WireSafe(Wire wire) {
        this.wire = Objects.requireNonNull(wire, "wire");
        wire.plugIn("сейф", sheets::add);
    }

    /** Листы, которые в нём лежат. */
    public List<String> sheets() {
        return List.copyOf(sheets);
    }

    /** Запереть сейф. */
    @Override
    public void close() {
        wire.unplug("сейф");
    }
}
