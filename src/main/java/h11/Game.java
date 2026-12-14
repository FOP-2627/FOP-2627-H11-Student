package h11;

import fopbot.*;
import h11.snakeParts.SnakeDrawing;
import h11.snakeParts.HeadSegment;
import h11.snakeParts.SnakeSegment;
import h11.food.Food;
import h11.food.FoodDrawing;
import h11.food.FoodService;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

import java.util.Comparator;
import java.util.Map;

@DoNotTouch
public class Game{

    private final FoodService foodService = new FoodService();

    /**
     * Initializes and starts the game.
     */
    public void start(){
        setupDrawingRegistry();
        setupWorld();
        Snake snake = createSnake();
        foodService.start();
        KeyInputHandler inputHandler = new KeyInputHandler(snake, () -> startLoop(snake));
        World.getGlobalWorld().getInputHandler().addKeyListener(inputHandler);
    }

    /**
     * Initializes the world.
     */
    private void setupWorld(){
        World.setSize(9,9);
        World.setDelay(90);
        World.setVisible(true);
    }

    /**
     * Sets the global DrawingRegistry and registers drawings for Food and SnakeSegment.
     * HeadSegment is prioritized.
     */
    private void setupDrawingRegistry(){
        World.getGlobalWorld().setDrawingRegistry(
            DrawingRegistry.builder(DrawingRegistry.DEFAULT)
                .addAll(
                    Map.ofEntries(
                        Map.entry(Food.class, new FoodDrawing()),
                        Map.entry(SnakeSegment.class, new SnakeDrawing())
                    )
                ).build(Comparator.comparingInt(entity -> entity instanceof HeadSegment ? 1 : 0))
        );
    }

    /**
     * Initializes a snake.
     * @return snake
     */
    private Snake createSnake(){
        return new Snake(new HeadSegment(World.getWidth()/2,World.getHeight()/2), foodService);
    }

    /**
     * Initializes the game loop for snake.
     * @param snake the snake instance to run the loop with
     */
    private void startLoop(Snake snake){
        GameLoop gameLoop = new GameLoop(snake);
        Thread gameLoopThread = new Thread(gameLoop);
        gameLoopThread.start();
    }
}
