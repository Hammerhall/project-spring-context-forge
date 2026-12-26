package io.hammerhall.springcontext.core.auc;

import java.util.ArrayList;
import java.util.List;

/**
 * Стол экспертизы: даёт заключение и ведёт протокол осмотра.
 */
public final class ExpertiseDesk implements Expertise {

    private final List<String> protocol = new ArrayList<>();

    @Override
    public synchronized String verdict(Lot lot) {
        String verdict = "лот " + lot.number() + " осмотрен";
        protocol.add(verdict);
        return verdict;
    }

    /** Протокол осмотра: заключения по порядку. */
    public synchronized List<String> protocol() {
        return List.copyOf(protocol);
    }
}
