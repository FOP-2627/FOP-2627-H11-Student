package h11;

import fopbot.Direction;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;

import javax.swing.*;
import java.awt.event.KeyEvent;

@DoNotTouch
public class KeyInputHandler implements java.awt.event.KeyListener {
    Snake snake;
    private final Runnable startAction;
    private boolean gameStarted;

    /**
     * Creates a key input handler for the specified snake.
     *
     * @param snake the snake controlled by this input handler
     * @param startAction the action to execute when the game starts
     */
    public KeyInputHandler(Snake snake, Runnable startAction){
        this.snake = snake;
        this.startAction = startAction;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if(!gameStarted) {
            gameStarted = true;
            SwingUtilities.invokeLater(startAction);
        }

        Direction newDir = null;
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT -> newDir = Direction.LEFT;
            case KeyEvent.VK_UP -> newDir = Direction.UP;
            case KeyEvent.VK_RIGHT -> newDir = Direction.RIGHT;
            case KeyEvent.VK_DOWN -> newDir = Direction.DOWN;
            case KeyEvent.VK_SPACE -> snake.detach();
        }

        snake.queueDirection(newDir);
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }

    @Override
    public void keyTyped(KeyEvent e) {

    }
}
