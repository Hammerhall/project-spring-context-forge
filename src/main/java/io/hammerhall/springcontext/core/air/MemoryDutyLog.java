package io.hammerhall.springcontext.core.air;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Журнал смены в памяти: записи — в порядке записи.
 */
public final class MemoryDutyLog implements DutyLog {

    private final List<LogEntry> entries = new ArrayList<>();

    @Override
    public synchronized void record(LogEntry entry) {
        entries.add(Objects.requireNonNull(entry, "entry"));
    }

    @Override
    public synchronized List<LogEntry> entries() {
        return List.copyOf(entries);
    }
}
