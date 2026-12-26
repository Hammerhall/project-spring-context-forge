package io.hammerhall.springcontext.core.auc;

import java.util.List;

/**
 * Распорядитель залов: знает, какие в доме есть, и записывает, какие открыть сегодня.
 */
public class HallPlanner {

    private final List<String> all;
    private List<String> open = List.of();

    /** Дом с этими залами. */
    public HallPlanner(List<String> all) {
        this.all = List.copyOf(all);
    }

    /** Все залы дома. */
    public List<String> all() {
        return all;
    }

    /** Открыть сегодня эти залы, в таком порядке; прежнее распоряжение больше не действует. */
    public void open(List<String> halls) {
        open = List.copyOf(halls);
    }

    /** Какие открыты. */
    public List<String> opened() {
        return open;
    }
}
