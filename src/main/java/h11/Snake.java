package h11;

import fopbot.Direction;
import fopbot.World;
import h11.list.MyLinkedList;
import h11.snakeParts.*;
import h11.food.FoodEatenListener;
import h11.food.FoodConsumeResult;
import h11.food.FoodEffect;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * The class Snake handles the snake movement, snake growth and game state.
 */
public class Snake {
    private final MyLinkedList<SnakeSegment> segments;
    private Direction direction = Direction.UP;
    private Direction pendingDirection = null;
    private final FoodEatenListener foodEatenListener;
    private final HeadSegment head;

    public Snake(HeadSegment head, FoodEatenListener foodEatenListener){
        this.head = head;
        segments = new MyLinkedList<>(this.head);
        this.foodEatenListener = foodEatenListener;
    }

    @StudentImplementationRequired()
    private void applyFoodEffect(FoodEffect effect) {
        switch (effect) {
            case GROW -> {
                // TODO: H11.1.3

            }

            case SHRINK -> {
                // TODO: H11.3.2

            }

            case ENABLE_DETACH -> {
                // TODO: 11.4.2
            }

            case NONE -> {}
        }
    }

    @StudentImplementationRequired("H11.2.5")
    private synchronized void updateBody() {

    }

    @StudentImplementationRequired("H11.4.3")
    public synchronized void detach(){

    }

    /**
     * Moves a BodySegment to the position of the head
     * and changes the segment's shape to a tail-shape.
     * @param segment the segment to move
     */
    @DoNotTouch
    private void moveSegmentToHeadAsTail(BodySegment segment) {
        segment.updateState(head.getPosition(), direction,  Shape.getTailShape(direction));
    }

    /**
     * Moves a BodySegment to the position of the head
     * and changes the segment's shape to a trunk-shape.
     * @param segment the segment to move
     */
    @DoNotTouch
    private void moveSegmentToHeadAsTrunk(BodySegment segment) {
        Shape trunkShape = Shape.getTrunkShape(
            head.getPreviousDirection(),
            direction
        );
        segment.updateState(head.getPosition(), direction, trunkShape);
    }

    /**
     * Adds a body segment in the Shape of TRUNK_STRAIGHT to the snake.
     * At first the new body segment is hidden by the head. It will be visible
     * within the next move.
     */
    @DoNotTouch
    private BodySegment getNewBodySegment() {
        return new BodySegment(head.getX(), head.getY(), Shape.TRUNK_STRAIGHT);
    }

    /**
     * Removes several snake segments from the world
     * @param lst a list of snake segments to remove
     */
    @DoNotTouch
    private void removeFieldEntities(MyLinkedList<SnakeSegment> lst){
        lst.forEach(this::removeFieldEntity);
    }

    /**
     * Removes a SnakeSegment from the field.
     * Removal of the snake's head leads to an exception.
     * @param segment the segment to remove.
     */
    @DoNotTouch
    private void removeFieldEntity(SnakeSegment segment){
        World.getGlobalWorld().removeFieldEntity(segment);
        if(segment.equals(head)) {
            throw new IllegalStateException("You beheaded the snake!");
        }

    }

    /**
     * lets the snake move and returns the new game state.
     * LOSE if the head either collides with a wall or body.
     * WIN if all fields are occupied by the snake.
     * CONTINUE if the movement was successful.
     * The movement:
     *      1. Tail gets set to head position.
     *         This method also adjusts the image (body shape)
     *         of body parts to enable the visualization of corners and tail.
     *      2. Head moves one step in the pendingDirection
     * @return Whether the movement was successfully or the game is won.
     */
    @DoNotTouch
    public GameState move() {
        applyPendingDirection();
        head.setDirection(direction);

        if (!head.isFrontClear())
            return GameState.LOSE;

        updateBody();

        if(!head.moveForwardIfPossible())
            return GameState.LOSE;

        return handleFoodCollision();
    }

    /**
     * Checks whether the snake's head consumes food at its current position,
     * applies the corresponding food effect and determines the resulting game state.
     * @return {@link GameState#WIN} if no space remains for new food, otherwise {@link GameState#CONTINUE}
     */
    @DoNotTouch
    private GameState handleFoodCollision() {
        FoodConsumeResult result = foodEatenListener.tryConsumeFoodAt(head.getPosition());

        applyFoodEffect(result.effect());

        return result.noMoreSpace()
            ? GameState.WIN
            : GameState.CONTINUE;
    }

    /**
     * Updates the next direction of the snake.
     */
    @DoNotTouch
    private synchronized void applyPendingDirection() {
        if (pendingDirection != null) {
            direction = pendingDirection;
            pendingDirection = null;
        }
    }

    /**
     * Updates upcoming direction of the snake. Backwards direction is not possible.
     *
     * @param newDir the new direction of the snake.
     */
    @DoNotTouch
    public synchronized void queueDirection(Direction newDir) {
        if (newDir == null) return;
        if (!isOpposite(newDir, direction)) {
            pendingDirection = newDir;
        }
    }

    /**
     * checks whether the given directions are opposite to each other
     *
     * @param a direction
     * @param b direction
     * @return true if opposite.
     */
    @DoNotTouch
    private boolean isOpposite(Direction a, Direction b) {
        return (a == Direction.UP && b == Direction.DOWN)
            || (a == Direction.DOWN && b == Direction.UP)
            || (a == Direction.LEFT && b == Direction.RIGHT)
            || (a == Direction.RIGHT && b == Direction.LEFT);
    }

    /**
     * Returns the current total amount of body segments.
     * @return amount of body segments
     */
    @DoNotTouch
    public int getScore(){
        return segments.getSize() - 1;
    }
}
