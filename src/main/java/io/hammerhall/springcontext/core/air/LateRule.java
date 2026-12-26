package io.hammerhall.springcontext.core.air;

/**
 * Правило опозданий: с какой задержки рейс считают опоздавшим и с какой пассажиров кормят.
 *
 * @param limit     порог опоздания, минуты: задержался дольше — рейс опоздал
 * @param mealAfter порог обеда, минуты: задержался дольше — пассажирам дают обед
 */
public record LateRule(int limit, int mealAfter) {

    /** Опоздал ли рейс, который задержался на столько минут. */
    public boolean late(int minutes) {
        return minutes > limit;
    }

    /** Кормить ли пассажиров рейса, который задержался на столько минут. */
    public boolean meal(int minutes) {
        return minutes > mealAfter;
    }
}
