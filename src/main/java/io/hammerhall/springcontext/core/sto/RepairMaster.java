package io.hammerhall.springcontext.core.sto;

import java.util.Optional;

/** Мастер по ремонту. */
public interface RepairMaster {

    /**
     * Взять вещь в починку: {@code часы}, {@code телефон}.
     *
     * @return квитанция — что и кто починил; не его дело — пусто
     */
    Optional<String> repair(String thing);
}
