package io.hammerhall.springcontext.core.auc;

/**
 * Электрический щиток дома: ток идёт через него, пока не опустят рубильник.
 */
public class Switchboard {

    private volatile boolean live = true;

    /** Есть ли ток. */
    public boolean isLive() {
        return live;
    }

    /** Опустить рубильник: тока больше нет. */
    public void cut() {
        live = false;
    }
}
