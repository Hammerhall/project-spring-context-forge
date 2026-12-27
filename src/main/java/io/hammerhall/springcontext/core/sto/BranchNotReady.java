package io.hammerhall.springcontext.core.sto;

import java.util.List;

/** Филиал открывать рано. */
public class BranchNotReady extends RuntimeException {

    private final transient List<Remark> remarks;

    /** @param remarks всё, что надо исправить */
    public BranchNotReady(List<Remark> remarks) {
        super("Филиал не готов: " + remarks);
        this.remarks = List.copyOf(remarks);
    }

    /** Всё, что надо исправить. */
    public List<Remark> remarks() {
        return remarks;
    }
}
