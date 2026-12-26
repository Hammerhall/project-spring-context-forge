package io.hammerhall.springcontext.core.sto;

import java.util.Objects;

/** Зал выдачи заказов. */
public final class PickupHall {

    private final BranchSetup setup;

    public PickupHall(BranchSetup setup) {
        this.setup = Objects.requireNonNull(setup, "setup");
        Objects.requireNonNull(setup.pickup(), "Филиал не сказал, каким быть залу выдачи");
    }

    /** Памятка покупателю. */
    public String note() {
        BranchSetup.Pickup hall = setup.pickup();
        return setup.name() + ": хранение " + hall.keepDays() + " дн., выдача с " + hall.opens() + ", с собой: " + String.join(" и ", hall.papers())
                + ", ячеек " + hall.cells().small() + " малых и " + hall.cells().large() + " больших";
    }
}
