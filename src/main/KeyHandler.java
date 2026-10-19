package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {

    GamePanel gamePanel;
    public boolean upPressed, downPressed, leftPressed, rightPressed, enterPressed;

    // Debug
    boolean checkDrawTime = false;

    public KeyHandler(GamePanel gamePanel) {

        this.gamePanel = gamePanel;
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {

        // Play state
        if (gamePanel.gameState == GamePanel.GameState.play) {

            switch (e.getKeyCode()) {

                // Movement
                case KeyEvent.VK_W -> upPressed = true;
                case KeyEvent.VK_S -> downPressed = true;
                case KeyEvent.VK_A -> leftPressed = true;
                case KeyEvent.VK_D -> rightPressed = true;

                // Pause
                case KeyEvent.VK_ESCAPE -> gamePanel.gameState = GamePanel.GameState.pause;

                // Dialogue
                case KeyEvent.VK_ENTER -> enterPressed = true;

                // Debug
                case KeyEvent.VK_T -> checkDrawTime = !checkDrawTime;
            }
        }

        // Pause state
        else if (gamePanel.gameState == GamePanel.GameState.pause) {

            if (e.getKeyCode() == KeyEvent.VK_ESCAPE)
                gamePanel.gameState = GamePanel.GameState.play;
        }

        // Dialogue state
        else if (gamePanel.gameState == GamePanel.GameState.dialogue) {

            if (e.getKeyCode() == KeyEvent.VK_ENTER)
                gamePanel.gameState = GamePanel.GameState.play;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

        switch (e.getKeyCode()) {

            case KeyEvent.VK_W -> upPressed = false;
            case KeyEvent.VK_S -> downPressed = false;
            case KeyEvent.VK_A -> leftPressed = false;
            case KeyEvent.VK_D -> rightPressed = false;
        }
    }
}
