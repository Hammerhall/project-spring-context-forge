package io.hammerhall.springcontext.core.auc;

import org.springframework.boot.ExitCodeGenerator;

/**
 * Ночной отчёт кассы. Денег не хватило — касса жалуется: её код завершения 3.
 */
public class TillReport implements ExitCodeGenerator {

    private boolean complains;

    /** В кассе не хватило денег. */
    public void moneyIsMissing() {
        complains = true;
    }

    /** На что жалуется касса: 3 — не сошлось, 0 — всё хорошо. */
    @Override
    public int getExitCode() {
        return complains ? 3 : 0;
    }
}
