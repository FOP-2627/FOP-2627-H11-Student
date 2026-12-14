package h11.food;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;

/**
 * Represents the result of consuming food.
 *
 * @param effect the effect caused by consuming the food
 * @param noMoreSpace whether no more space is available for additional food
 */
@DoNotTouch
public record FoodConsumeResult(
    FoodEffect effect,
    boolean noMoreSpace) {

    /**
     * Creates a result indicating that no food was found.
     *
     * @return a result with no effect and no available space
     */
    public static FoodConsumeResult noFoodFound() {
        return new FoodConsumeResult(FoodEffect.NONE, false);
    }
}
