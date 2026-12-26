package io.hammerhall.springcontext.core.auc;

import java.util.List;

/**
 * Каталог лотов дома — что продаётся на торгах.
 */
public interface LotCatalog {

    /** Лоты в порядке каталога. */
    List<Lot> lots();
}
