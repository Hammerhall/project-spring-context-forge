package io.hammerhall.springcontext.core.air;

/**
 * Самописец: хранит, чем кончилось каждое дело.
 */
public interface Recorder {

    /**
     * Записать исход. Самописец — прибор и сам иногда ломается: тогда метод бросает ошибку, и записи нет.
     *
     * @param work    какое дело: {@code FuelDesk.order}
     * @param outcome чем кончилось: {@code успешно} или {@code сбой: TankEmptyException}
     */
    void write(String work, String outcome);
}
