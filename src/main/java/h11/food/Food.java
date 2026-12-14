package h11.food;

import fopbot.FieldEntity;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

import java.awt.*;

@DoNotTouch
public abstract class Food extends FieldEntity {
    /**
     * Constructs a new {@code FieldEntity} at the specified coordinates.
     *
     * @param position The position of the Food
     */
    public Food(Point position) {
        super(position.x, position.y);
    }

    /**
     * Returns the current position
     * @return position
     */
    public Point getPosition(){
        return new Point(getX(), getY());
    }

    /**
     * Returns the special effect a specific food entity has.
     * @return special effect
     */
    public abstract FoodEffect getEffect();
}
