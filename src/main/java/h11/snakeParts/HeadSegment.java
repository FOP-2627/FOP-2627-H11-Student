package h11.snakeParts;

import fopbot.Direction;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

/**
 * object used as snake head.
 */
@DoNotTouch
public class HeadSegment extends SnakeSegment {
    private Direction previousDirection;

    public HeadSegment(int x, int y) {
        super(x, y);
    }

    /**
     * Moves the head one field forward if the field in front is clear.
     * After moving, checks whether the head occupies the same field as another robot.
     * @return true if the move was successful without stepping on another robot
     */
    public boolean moveForwardIfPossible() {
        if(!isFrontClear())
            return false;

        super.move();

        return !isOnAnotherRobot();
    }

    /**
     * Turns the head towards the given direction and saves the old direction.
     * @param dir new direction to face
     */
    public void setDirection(Direction dir) {
        if (dir == null) {
            throw new IllegalArgumentException("direction must not be null");
        }

        saveCurrentDirection();
        while(getDirection() != dir)
            turnLeft();
    }

    /**
     * Saves the current direction of the head.
     */
    private void saveCurrentDirection() {
        previousDirection = getDirection();
    }

    /**
     * returns the previous direction of the head.
     * @return previous direction
     */
    public Direction getPreviousDirection() {
        if(previousDirection == null)
            throw new IllegalStateException("Previous direction is not available yet.");
        return previousDirection;
    }
}
