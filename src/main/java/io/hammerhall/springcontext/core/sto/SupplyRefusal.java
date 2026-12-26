package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Почему не взяли.
 *
 * @param check какая проверка не сошлась
 * @param who   кто в этом замешан; {@code null} — никто
 */
public record SupplyRefusal(SupplyCheck check, String who) {

    public SupplyRefusal {
        Objects.requireNonNull(check, "check");
    }
}
