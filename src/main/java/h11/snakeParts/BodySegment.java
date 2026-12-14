package h11.snakeParts;

import fopbot.Direction;
import org.jetbrains.annotations.NotNull;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

import java.awt.*;

/**
 * Object used as every part other than head. (snake trunk and snake tail)
 * A body segment does not turn. For that reason the direction of a body segment
 * is simulated by the parameter orientation.
 */
@DoNotTouch
public class BodySegment extends SnakeSegment {
    private Direction orientation; // Simulates the direction of a body segment. Body segments do not turn because it takes too long.
    private Shape shape;
    private boolean detachAbility;

    public BodySegment(int x, int y, Shape shape) {
        super(x, y);
        this.shape = shape;
    }

    /**
     * Used to reposition the body segment
     * A repositioning requires a new orientation of the body segment and a new shape.
     * @param position new position in world
     * @param orientation direction
     * @param shape shape
     */
    public void updateState(Point position, Direction orientation, Shape shape) {
        setOrientation(orientation);
        updateBodyShape(shape);
        setField(position.x, position.y);
    }

    /**
     * Changes the shape of the body segment to the given one.
     * @param shape the new shape
     */
    public void updateBodyShape(Shape shape){
        this.shape = shape;
    }

    /**
     * Returns the current shape of the body segment.
     * @return shape
     */
    public Shape getShape(){
        return shape;
    }

    /**
     * Turns on or off the detach ability.
     * @param detachAbility true for on, false for off
     */
    public void setDetachAbility(boolean detachAbility) {
        this.detachAbility = detachAbility;
    }

    /**
     * Updates the orientation of the body segment
     * @param orientation new orientation
     */
    public void setOrientation(Direction orientation){
        this.orientation = orientation;
    }

    /**
     * Returns the current orientation of the body segment.
     * @return orientation
     */
    public @NotNull Direction getOrientation(){
        if(orientation == null)
            throw new IllegalStateException("Direction is not set yet!");
        return orientation;
    }

    /**
     * Returns whether the detach ability is active.
     * @return whether the detach ability is active.
     */
    public boolean isDetachAbilityActive(){
        return detachAbility;
    }
}
