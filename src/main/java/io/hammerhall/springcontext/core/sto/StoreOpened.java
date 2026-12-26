package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Новость: склад открыли.
 *
 * @param store который: «на Заречной»
 */
public record StoreOpened(String store) {

    public StoreOpened {
        Objects.requireNonNull(store, "store");
    }
}
