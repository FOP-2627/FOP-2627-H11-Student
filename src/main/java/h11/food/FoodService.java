package h11.food;

import fopbot.World;

import java.awt.*;
import java.util.Optional;


public class FoodService implements FoodEatenListener {
    private Food food;
    int spawnDetachFruitIn = -1; //TODO: change if you want to test the detach ability.
    int spawnShrinkFruitIn = -1; //TODO: change if you want to test the shrink ability.

    /**
     * Starts the food service by spawning the first food.
     */
    public void start() {
        spawnFood();
    }

    @Override
    public FoodConsumeResult tryConsumeFoodAt(Point position) {
        if(food == null)
            throw new IllegalStateException("Cannot consume food because no food is currently spawned.");

        if (!food.getPosition().equals(position)) {
            return FoodConsumeResult.noFoodFound();
        }

        System.out.println(food.getClass().getSimpleName() + " eaten.");

        FoodEffect effect = food.getEffect();
        removeCurrentFood();

        return new FoodConsumeResult(
            effect,
            !spawnFood()
        );
    }

    /**
     * Places a food object in the world and makes it visible.
     * @return whether spawning was successful.
     */
    private boolean spawnFood() {
        Optional<Point> position = getRandomFreePosition();

        if (position.isEmpty()) {
            return false;
        }

        food = createFoodInstance(position.get());

        World.getGlobalWorld().placeFieldEntity(food);

        return true;
    }

    /**
     * Creates a new food object
     * @param position the position to place the food at
     * @return new food
     */
    private Food createFoodInstance(Point position) {
        Food newFood;

        if (spawnDetachFruitIn == 0) {
            newFood = new DetachFruit(position);
            spawnDetachFruitIn = -1;
        } else if (spawnShrinkFruitIn == 0) {
            newFood = new ShrinkFruit(position);
            spawnShrinkFruitIn = -1;
        } else {
            newFood = new NormalFruit(position);
        }

        spawnDetachFruitIn--;
        spawnShrinkFruitIn--;

        return newFood;
    }

    /**
     * Returns the position of a random and unoccupied field
     * @return position of the unoccupied field
     */
    private Optional<Point> getRandomFreePosition() {
        int chosenX = -1, chosenY = -1;
        int freeCount = 0;

        for (int x = 0; x < World.getWidth(); x++) {
            for (int y = 0; y < World.getHeight(); y++) {
                if (!isOccupied(x, y)) {
                    freeCount++;

                    if (Math.random() < 1.0 / freeCount) {
                        chosenX = x;
                        chosenY = y;
                    }
                }
            }
        }

        if (freeCount == 0)
            return Optional.empty();
        else return Optional.of(new Point(chosenX, chosenY));
    }

    /**
     * Returns whether the field is occupied by any field entity.
     * @param x x coordinate of field
     * @param y y coordinate of field
     * @return whether the field is occupied
     */
    private boolean isOccupied(int x, int y) {
        return !World.getGlobalWorld().getField(x, y).getEntities().isEmpty();
    }

    /**
     * Removes the current food from the world and the attribute food.
     */
    private void removeCurrentFood() {
        if (food != null) {
            World.getGlobalWorld().removeFieldEntity(food);
            food = null;
        }
    }
}
