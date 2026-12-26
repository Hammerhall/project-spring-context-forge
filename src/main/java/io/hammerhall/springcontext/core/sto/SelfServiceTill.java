package io.hammerhall.springcontext.core.sto;

/**
 * Касса самообслуживания.
 */
public class SelfServiceTill extends HallTill {

    /** Позвать продавца. */
    public String callHelp() {
        return "сейчас подойдут";
    }
}
