package io.hammerhall.springcontext.core.auc;

/** Экран в приёмной: гости, которым не хватило места в зале, следят по нему за торгами. */
public interface LobbyScreen {

    /** Показать цену вместо прежней. */
    void show(Money price);
}
