package io.hammerhall.springcontext.core.auc;

import java.util.List;

/**
 * Брони зала: какие стулья сейчас держат за гостями.
 */
public interface ChairHolds {

    /** Все брони, какие есть сейчас. */
    List<ChairHold> all();

    /** Снять бронь: стул снова свободен. */
    void release(String chair);
}
