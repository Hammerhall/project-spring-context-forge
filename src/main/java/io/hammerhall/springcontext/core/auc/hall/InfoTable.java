package io.hammerhall.springcontext.core.auc.hall;

/**
 * Справочный стол в зале.
 */
public class InfoTable {

    /** Ответить гостю, где искать лот. */
    public String whereIs(Guest guest, String lot) {
        return guest.name() + ", " + lot + " — во втором ряду";
    }

    /** Разложить свежие программки. */
    public String layOut(int programmes) {
        return "программок на столе: " + programmes;
    }
}
