package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/** Проверка, без которой часть или вещь не берут. */
public sealed interface SupplyCheck {

    /**
     * В настройках магазина записано именно это.
     *
     * @param key   имя настройки: {@code scales.enabled}
     * @param value какой она должна быть
     */
    record Setting(String key, String value) implements SupplyCheck {

        public Setting {
            Objects.requireNonNull(key, "key");
            Objects.requireNonNull(value, "value");
        }
    }

    /**
     * Такая вещь в магазине есть.
     *
     * @param type какая
     */
    record Present(Class<?> type) implements SupplyCheck {

        public Present {
            Objects.requireNonNull(type, "type");
        }
    }

    /**
     * Такой вещи в магазине нет.
     *
     * @param type какой
     */
    record Missing(Class<?> type) implements SupplyCheck {

        public Missing {
            Objects.requireNonNull(type, "type");
        }
    }
}
