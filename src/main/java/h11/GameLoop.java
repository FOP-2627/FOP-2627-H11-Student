package h11;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;

@DoNotTouch
public class GameLoop implements Runnable {

    private final Snake snake;
    private boolean running = true;

    public GameLoop(Snake snake) {
        this.snake = snake;
    }

    public void stop() {
        running = false;
    }

    @Override
    public void run() {
        while (running) {

            GameState state = update();

            switch (state) {
                case CONTINUE -> {
                    // game continues
                }
                case WIN -> {
                    System.out.println("YOU WON!");
                    stop();
                }
                case LOSE -> {
                    System.out.println("\nGAME OVER \n SCORE: " + snake.getScore());
                    stop();
                }
            }
        }
    }

    private GameState update() {
        return snake.move();
    }
}
