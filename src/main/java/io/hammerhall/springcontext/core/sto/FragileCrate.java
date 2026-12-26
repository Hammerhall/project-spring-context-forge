package io.hammerhall.springcontext.core.sto;

/** Ящик поставщика посуды: внутри бокалы. */
public class FragileCrate extends Crate {

    private int glasses = 48;

    public FragileCrate() {
        super("бокалы");
    }

    /** Разбили один. */
    public void drop() {
        glasses--;
    }

    /** Сколько бокалов цело. */
    public int glasses() {
        return glasses;
    }
}
