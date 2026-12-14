package h11.snakeParts;

import fopbot.Robot;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

import java.awt.*;

/**
 * Base class for a segment of snake.
 */
@DoNotTouch
public abstract class SnakeSegment extends Robot {
    public SnakeSegment(int x, int y) {
        super(x, y);
    }

    /**
     * Returns the current position
     * @return position
     */
    public Point getPosition() {
        return new Point(getX(), getY());
    }
}
