package io.hammerhall.springcontext.core.sto;

import java.time.LocalTime;
import java.util.List;

/** Как устроен филиал. */
public interface BranchSetup {

    /** Вывеска. */
    String name();

    /** Зал выдачи заказов. */
    Pickup pickup();

    /** Правила зала выдачи. */
    interface Pickup {

        /** Сколько дней хранят заказ. */
        int keepDays();

        /** С какого часа выдают. */
        LocalTime opens();

        /** Что взять с собой. */
        List<String> papers();

        /** Ячейки, в которых лежат заказы. */
        Cells cells();
    }

    /** Ячейки зала выдачи. */
    interface Cells {

        /** Сколько малых. */
        int small();

        /** Сколько больших. */
        int large();
    }
}
