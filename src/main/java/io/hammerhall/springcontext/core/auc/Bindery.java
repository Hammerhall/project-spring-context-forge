package io.hammerhall.springcontext.core.auc;

/**
 * Переплётная: печатает и переплетает толстые каталоги.
 */
public interface Bindery {

    /** Напечатать и переплести новый каталог. Дело долгое: возвращает, только когда каталог готов. */
    ThickCatalogue bind();
}
