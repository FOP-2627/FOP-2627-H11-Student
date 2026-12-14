package h11.food;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;

import java.awt.*;

@DoNotTouch
public interface FoodEatenListener {

    /**
     * Consumes food at given position if available
     * @param position the position to look for food
     * @return FoodConsumeResult
     */
    FoodConsumeResult tryConsumeFoodAt(Point position);
}
