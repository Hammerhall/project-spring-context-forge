package io.hammerhall.springcontext.core.sto;

/** Ящик с гирями: такие сравнивают по весу. */
public class IronCrate extends Crate implements Comparable<IronCrate> {

    private final int kilograms;

    public IronCrate() {
        this(16);
    }

    /** @param kilograms сколько весит */
    public IronCrate(int kilograms) {
        super("гири");
        this.kilograms = kilograms;
    }

    /** Сколько весит, в килограммах. */
    public int kilograms() {
        return kilograms;
    }

    @Override
    public int compareTo(IronCrate other) {
        return Integer.compare(kilograms, other.kilograms());
    }
}
