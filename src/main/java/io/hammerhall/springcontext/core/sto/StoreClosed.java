package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Новость: склад закрыли.
 *
 * @param store который: «на Заречной»
 */
public record StoreClosed(String store) {

    public StoreClosed {
        Objects.requireNonNull(store, "store");
    }
}
