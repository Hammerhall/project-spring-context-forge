package io.hammerhall.springcontext.core.air;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Диспетчер: ведёт рейс от стоянки до взлёта и о каждом шаге пишет в журнал приложения — под именем
 * {@code flight.dispatch}. О каком рейсе строка, в её тексте не сказано.
 */
public final class Dispatcher {

    private static final Logger LOG = LoggerFactory.getLogger("flight.dispatch");

    private volatile boolean runwayClosed;

    /** Провести рейс до взлёта. Полоса закрыта — {@link IllegalStateException}. */
    public void guide(String flight) {
        LOG.info("просит руление");
        if (runwayClosed) {
            LOG.warn("полоса закрыта, рейс ждёт");
            throw new IllegalStateException("Полоса закрыта, взлёта нет: " + flight);
        }
        LOG.info("полоса свободна");
        LOG.info("взлёт разрешён");
    }

    /** Закрыть полосу — или открыть снова. */
    public void runwayClosed(boolean closed) {
        runwayClosed = closed;
    }

    /** Строка обо всей смене, а не об одном рейсе. */
    public void note(String text) {
        LOG.info(text);
    }
}
