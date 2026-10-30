package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {

    GamePanel gamePanel;
    public boolean upPressed, downPressed, leftPressed, rightPressed, enterPressed, shotKeyPressed;

    boolean showDebugText = false;

    public KeyHandler(GamePanel gamePanel) {

        this.gamePanel = gamePanel;
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {

        switch (gamePanel.gameState) {

            case title -> titleState(e);
            case play -> playState(e);
            case pause -> pauseState(e);
            case dialogue -> dialogueState(e);
            case character -> characterState(e);
        }
    }

    public void titleState(KeyEvent e) {

        switch (gamePanel.ui.titleScreenState) {

            case first -> {
                switch (e.getKeyCode()) {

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

            case second -> {
                switch (e.getKeyCode()) {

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
                        } else if (gamePanel.ui.commandNumber == 1) {
                            System.out.println("Do some thief specific stuff!");
                            gamePanel.gameState = GamePanel.GameState.play;
                        } else if (gamePanel.ui.commandNumber == 2) {
                            System.out.println("Do some sorcerer specific stuff!");
                            gamePanel.gameState = GamePanel.GameState.play;
                        } else if (gamePanel.ui.commandNumber == 3) {
                            gamePanel.ui.titleScreenState = UI.TitleScreenState.first;
                        }
                    }
                }
            }
        }
    }

    public void playState(KeyEvent e) {

        switch (e.getKeyCode()) {

            // Movement
            case KeyEvent.VK_W -> upPressed = true;
            case KeyEvent.VK_S -> downPressed = true;
            case KeyEvent.VK_A -> leftPressed = true;
            case KeyEvent.VK_D -> rightPressed = true;

            // Pause
            case KeyEvent.VK_ESCAPE -> gamePanel.gameState = GamePanel.GameState.pause;

            // Dialogue / attack
            case KeyEvent.VK_ENTER -> enterPressed = true;

            // Shot projectile
            case KeyEvent.VK_F -> shotKeyPressed = true;

            // Character
            case KeyEvent.VK_C -> gamePanel.gameState = GamePanel.GameState.character;

            // [DEBUG]
            case KeyEvent.VK_T -> showDebugText = !showDebugText;
            case KeyEvent.VK_R -> gamePanel.tileManager.loadMap("/maps/world02.txt");
        }
    }

    public void pauseState(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_ESCAPE)
            gamePanel.gameState = GamePanel.GameState.play;
    }

    public void dialogueState(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_ENTER)
            gamePanel.gameState = GamePanel.GameState.play;
    }

    public void characterState(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_C)
            gamePanel.gameState = GamePanel.GameState.play;

        // Slot cursor
        if (e.getKeyCode() == KeyEvent.VK_W) {
            if (gamePanel.ui.slotRow != 0) {
                gamePanel.ui.slotRow--;
                gamePanel.playSoundEffect(9);
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_S) {
            if (gamePanel.ui.slotRow != 3) {
                gamePanel.ui.slotRow++;
                gamePanel.playSoundEffect(9);
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_A) {
            if (gamePanel.ui.slotColumn != 0) {
                gamePanel.ui.slotColumn--;
                gamePanel.playSoundEffect(9);
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_D) {
            if (gamePanel.ui.slotColumn != 4) {
                gamePanel.ui.slotColumn++;
                gamePanel.playSoundEffect(9);
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            gamePanel.player.selectItem();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

        switch (e.getKeyCode()) {

            case KeyEvent.VK_W -> upPressed = false;
            case KeyEvent.VK_S -> downPressed = false;
            case KeyEvent.VK_A -> leftPressed = false;
            case KeyEvent.VK_D -> rightPressed = false;
            case KeyEvent.VK_F -> shotKeyPressed = false;
        }
    }
}
