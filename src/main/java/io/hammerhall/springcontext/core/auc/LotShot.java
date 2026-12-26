package io.hammerhall.springcontext.core.auc;

import java.util.Objects;

/**
 * Лот снят: сообщение о готовом снимке.
 *
 * @param lotNumber номер лота: {@code L-101}
 * @param photo     имя снимка
 */
public record LotShot(String lotNumber, String photo) {

    public LotShot {
        Objects.requireNonNull(lotNumber, "lotNumber");
        Objects.requireNonNull(photo, "photo");
    }
}
