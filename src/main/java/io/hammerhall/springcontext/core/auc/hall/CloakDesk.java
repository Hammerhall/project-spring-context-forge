package io.hammerhall.springcontext.core.auc.hall;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Гардероб в зале.
 */
public class CloakDesk {

    private static final int HOOKS = 200;

    private final Map<Guest, String> coats = new ConcurrentHashMap<>();

    /** Принять пальто. */
    public String take(Guest guest, String coat) {
        coats.put(guest, coat);
        return guest.name() + ": " + coat + " в гардеробе";
    }

    /** Выдать пальто. Гость ничего не сдавал — ошибка. */
    public String giveBack(Guest guest) {
        String coat = coats.remove(guest);
        if (coat == null) {
            throw new IllegalStateException(guest.name() + " ничего не сдавал");
        }
        return guest.name() + ": " + coat;
    }

    /** Перевесить пальто гостя на другой крючок. */
    public String rehang(String hook, Guest guest) {
        return coats.getOrDefault(guest, "пусто") + " — крючок " + hook;
    }

    /** Сколько крючков свободно. */
    public int freeHooks() {
        return HOOKS - coats.size();
    }
}
