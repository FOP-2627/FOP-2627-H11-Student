package h11.snakeParts;

import fopbot.Direction;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

/**
 * Visual shapes a snake body segment can take, including the rotation index
 * used to select a pre-rendered SVG variant.
 */
@DoNotTouch
public enum Shape {
    TRUNK_CORNER_TOP_RIGHT(0),
    TRUNK_CORNER_BOTTOM_RIGHT(1),
    TRUNK_CORNER_BOTTOM_LEFT(2),
    TRUNK_CORNER_TOP_LEFT(3),

    TRUNK_STRAIGHT(0),

    TAIL_UP(0), // Tip of the tail shows UP
    TAIL_RIGHT(1),
    TAIL_DOWN(2),
    TAIL_LEFT(3);

    private final int rotationIndex;

    Shape(int rotationIndex) {
        this.rotationIndex = rotationIndex;
    }

    public int getRotationIndex() {
        return rotationIndex;
    }

    /**
     * returns the tail shape with the opposite direction to the given direction.
     * @param direction movement direction
     * @return matching tail shape to direction
     */
    public static Shape getTailShape(Direction direction) {
        return switch (direction) {
            case UP -> Shape.TAIL_DOWN;
            case DOWN -> Shape.TAIL_UP;
            case LEFT -> Shape.TAIL_RIGHT;
            case RIGHT -> Shape.TAIL_LEFT;
        };
    }

    /**
     * Trunk means every part of the snake except head and tail.
     * Returns the shape of trunk matching the direction switch.
     * @param prev previous Direction
     * @param current new Direction
     * @return shape of trunk
     */
    public static Shape getTrunkShape(Direction prev, Direction current) {
        if (prev == current)
            return TRUNK_STRAIGHT;
        if (prev == Direction.RIGHT && current == Direction.DOWN
            || prev == Direction.UP && current == Direction.LEFT)
            return TRUNK_CORNER_TOP_RIGHT;
        if (prev == Direction.DOWN && current == Direction.LEFT
            || prev == Direction.RIGHT && current == Direction.UP)
            return TRUNK_CORNER_BOTTOM_RIGHT;
        if (prev == Direction.LEFT && current == Direction.UP
            || prev == Direction.DOWN && current == Direction.RIGHT)
            return TRUNK_CORNER_BOTTOM_LEFT;
        return TRUNK_CORNER_TOP_LEFT;
    }
}
