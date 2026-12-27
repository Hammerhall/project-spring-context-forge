package io.hammerhall.springcontext.core.auc.office;

import io.hammerhall.springcontext.core.auc.hall.Guest;

/**
 * Приглашения: их рассылает контора.
 */
public class Invitations {

    /** Послать гостю приглашение. */
    public String send(Guest guest) {
        return "приглашение: " + guest.name();
    }
}
