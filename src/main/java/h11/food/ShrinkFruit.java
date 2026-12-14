package h11.food;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;

import java.awt.*;

@DoNotTouch
public class ShrinkFruit extends Food{
    /**
     * Constructs a new {@code FieldEntity} at the specified coordinates.
     *
     * @param position The position of the food
     */
    public ShrinkFruit(Point position) {
        super(position);
    }

    @Override
    public FoodEffect getEffect() {
        return FoodEffect.SHRINK;
    }
}
