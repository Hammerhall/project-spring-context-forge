package io.hammerhall.springcontext.core.auc;

/**
 * Порядки буфета: сколько в нём столов и до какого часа греют самовар.
 */
public class TeaRules {

    private int tables;
    private String samovarUntil;

    public int getTables() {
        return tables;
    }

    public void setTables(int tables) {
        this.tables = tables;
    }

    /** До какого часа греют самовар: {@code 22:30}. */
    public String getSamovarUntil() {
        return samovarUntil;
    }

    public void setSamovarUntil(String samovarUntil) {
        this.samovarUntil = samovarUntil;
    }
}
