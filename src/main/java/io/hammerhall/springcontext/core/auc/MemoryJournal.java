package io.hammerhall.springcontext.core.auc;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Журнал торгов в памяти: записи — в порядке записи.
 */
public final class MemoryJournal implements AuctionJournal {

    private final List<JournalEntry> entries = new ArrayList<>();

    @Override
    public synchronized void record(JournalEntry entry) {
        entries.add(Objects.requireNonNull(entry, "entry"));
    }

    @Override
    public synchronized List<JournalEntry> entries() {
        return List.copyOf(entries);
    }
}
