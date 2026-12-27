package io.hammerhall.springcontext.core.air;

/**
 * Бригада у трапа: ведёт пассажиров от выхода до кресел.
 */
public interface RampCrew {

    /**
     * Посадить пассажиров рейса. Возвращается, когда все сели, и говорит, сколько их. Трап не подошёл, дверь не
     * открылась — посадка кончается ошибкой.
     */
    int board(String airport, String flight);
}
