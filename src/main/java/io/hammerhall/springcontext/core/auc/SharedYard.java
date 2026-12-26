package io.hammerhall.springcontext.core.auc;

import java.util.Set;
import java.util.TreeSet;

/**
 * Общий двор за домами: калитка одна на всю улицу, а въезжают по пропуску.
 */
public class SharedYard {

    private final Set<String> tenants = new TreeSet<>();
    private boolean gateOpen = true;

    /** Арендовать место во дворе и получить пропуск. */
    public synchronized YardPass rent(String house) {
        tenants.add(house);
        return new YardPass(this, house);
    }

    /** Кто сейчас арендует двор. */
    public synchronized Set<String> tenants() {
        return Set.copyOf(tenants);
    }

    /** Открыта ли калитка. */
    public synchronized boolean gateOpen() {
        return gateOpen;
    }

    synchronized boolean lets(String house) {
        return gateOpen && tenants.contains(house);
    }

    synchronized void leave(String house) {
        tenants.remove(house);
    }

    synchronized void gate(boolean open) {
        gateOpen = open;
    }
}
