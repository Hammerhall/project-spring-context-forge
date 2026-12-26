package io.hammerhall.springcontext.core.sto;

import java.util.List;
import java.util.Optional;

/**
 * Мастера за одним длинным столом. Вещь передают от первого к последнему, и чинит её первый, кто за неё берётся.
 */
public final class RepairRow {

    private final List<RepairMaster> masters;

    /** @param masters кто сидит за столом — от первого к последнему */
    public RepairRow(List<RepairMaster> masters) {
        this.masters = List.copyOf(masters);
    }

    /** Починить вещь; ответ — квитанция. Не взялся никто — {@link IllegalStateException}. */
    public String repair(String thing) {
        for (RepairMaster master : masters) {
            Optional<String> receipt = master.repair(thing);
            if (receipt.isPresent()) {
                return receipt.get();
            }
        }
        throw new IllegalStateException("За это не взялся никто: " + thing);
    }
}
