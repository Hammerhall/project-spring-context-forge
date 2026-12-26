package io.hammerhall.springcontext.core.sto;

/** Железные ставни с мотором: он их опускает, как только его включили. */
public final class Shutters {

    /** Как стоят ставни. */
    public String state() {
        return "опущены";
    }
}
