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

        // Title state
        if (gamePanel.gameState == GamePanel.GameState.title) {

            // First title screen
            if (gamePanel.ui.titleScreenState == UI.TitleScreenState.first) {

                switch (e.getKeyCode()) {

                    // Title options navigation
                    case KeyEvent.VK_W -> {
                        gamePanel.ui.commandNumber--;
                        if (gamePanel.ui.commandNumber < 0)
                            gamePanel.ui.commandNumber = 2;
                    }
                    case KeyEvent.VK_S -> {
                        gamePanel.ui.commandNumber++;
                        if (gamePanel.ui.commandNumber > 2)
                            gamePanel.ui.commandNumber = 0;
                    }
                    case KeyEvent.VK_ENTER -> {
                        if (gamePanel.ui.commandNumber == 0)
                            gamePanel.ui.titleScreenState = UI.TitleScreenState.second;
                        else if (gamePanel.ui.commandNumber == 2)
                            System.exit(0);
                    }
                }
            }

            // Second title screen
            else if (gamePanel.ui.titleScreenState == UI.TitleScreenState.second) {

                switch (e.getKeyCode()) {

                    // Title options navigation
                    case KeyEvent.VK_W -> {
                        gamePanel.ui.commandNumber--;
                        if (gamePanel.ui.commandNumber < 0)
                            gamePanel.ui.commandNumber = 3;
                    }
                    case KeyEvent.VK_S -> {
                        gamePanel.ui.commandNumber++;
                        if (gamePanel.ui.commandNumber > 3)
                            gamePanel.ui.commandNumber = 0;
                    }
                    case KeyEvent.VK_ENTER -> {
                        if (gamePanel.ui.commandNumber == 0) {
                            System.out.println("Do some fighter specific stuff!");
                            gamePanel.gameState = GamePanel.GameState.play;
                            // gamePanel.playMusic(0);
                        } else if (gamePanel.ui.commandNumber == 1) {
                            System.out.println("Do some thief specific stuff!");
                            gamePanel.gameState = GamePanel.GameState.play;
                            // gamePanel.playMusic(0);
                        } else if (gamePanel.ui.commandNumber == 2) {
                            System.out.println("Do some sorcerer specific stuff!");
                            gamePanel.gameState = GamePanel.GameState.play;
                            // gamePanel.playMusic(0);
                        }
                        else if (gamePanel.ui.commandNumber == 3) {
                            gamePanel.ui.titleScreenState = UI.TitleScreenState.first;
                        }
                    }
                }
            }
        }

        // Play state
        else if (gamePanel.gameState == GamePanel.GameState.play) {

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
