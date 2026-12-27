package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/**
 * Замечание перед открытием.
 *
 * @param setting о чём оно: имя настройки, {@code branch.bank}
 * @param advice  что сделать
 */
public record Remark(String setting, String advice) {

    public Remark {
        Objects.requireNonNull(setting, "setting");
    }
}
