package io.hammerhall.springcontext.core.auc;

/**
 * Буфет дома: самовар у него свой, а живёт он по порядкам, которые ему дали.
 */
public class TeaRoom {

    private final TeaRules rules;
    private final Samovar samovar;

    public TeaRoom(TeaRules rules, Samovar samovar) {
        this.rules = rules;
        this.samovar = samovar;
    }

    /** Табличка у входа: {@code столов 12, самовар до 22:30}. */
    public String sign() {
        return "столов " + rules.getTables() + ", " + samovar.heatUntil(rules.getSamovarUntil());
    }
}
