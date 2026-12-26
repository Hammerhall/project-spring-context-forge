package io.hammerhall.springcontext.core.auc;

/**
 * Хранилище дома: ячейки с вещами, которые ждут своего дня.
 */
public class Vault {

    /** Открыть ячейку; ответ — что увидел тот, кто пришёл. */
    public String open(String who, String box) {
        return who + " открывает ячейку " + box;
    }
}
