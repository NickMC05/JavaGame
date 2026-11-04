package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {

    GamePanel gamePanel;
    public boolean upPressed, downPressed, leftPressed, rightPressed, enterPressed, shotKeyPressed, spacePressed;

    // [DEBUG]
    boolean showDebugText = false;
    public boolean godModeOn = false;

    public KeyHandler(GamePanel gamePanel) {

        this.gamePanel = gamePanel;
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {

        switch (gamePanel.gameState) {

            case title              -> titleState(e);
            case play               -> playState(e);
            case pause              -> pauseState(e);
            case dialogue, cutscene -> dialogueState(e);
            case character          -> characterState(e);
            case options            -> optionsState(e);
            case gameOver           -> gameOverState(e);
            case trade              -> tradeState(e);
            case map                -> mapState(e);
        }
    }

    private void titleState(KeyEvent e) {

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
                if (gamePanel.ui.commandNumber == 0) {
                    gamePanel.gameState = GamePanel.GameState.play;
                    // gamePanel.playMusic(0);
                    // [TEST]
                    gamePanel.playMusic(19);
                }
                else if (gamePanel.ui.commandNumber == 1) {
                    gamePanel.saveLoad.load();
                    gamePanel.gameState = GamePanel.GameState.play;
                    // gamePanel.playMusic(0);
                    // [TEST]
                    gamePanel.playMusic(19);
                }
                else if (gamePanel.ui.commandNumber == 2)
                    System.exit(0);
            }
        }
    }

    private void playState(KeyEvent e) {

        switch (e.getKeyCode()) {

            // Movement
            case KeyEvent.VK_W -> upPressed = true;
            case KeyEvent.VK_S -> downPressed = true;
            case KeyEvent.VK_A -> leftPressed = true;
            case KeyEvent.VK_D -> rightPressed = true;

            // Pause
            case KeyEvent.VK_P -> gamePanel.gameState = GamePanel.GameState.pause;

            // Dialogue / attack
            case KeyEvent.VK_ENTER -> enterPressed = true;

            // Shot projectile
            case KeyEvent.VK_F -> shotKeyPressed = true;

            // Character
            case KeyEvent.VK_C -> gamePanel.gameState = GamePanel.GameState.character;

            // Options
            case KeyEvent.VK_ESCAPE -> gamePanel.gameState = GamePanel.GameState.options;

            // Map
            case KeyEvent.VK_M -> gamePanel.gameState = GamePanel.GameState.map;
            case KeyEvent.VK_X -> gamePanel.map.miniMapOn = !gamePanel.map.miniMapOn;

            // Guard
            case KeyEvent.VK_SPACE -> spacePressed = true;

            // [DEBUG]
            case KeyEvent.VK_T -> showDebugText = !showDebugText;
            case KeyEvent.VK_G -> godModeOn = !godModeOn;
        }
    }

    private void pauseState(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_P)
            gamePanel.gameState = GamePanel.GameState.play;
    }

    private void dialogueState(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_ENTER)
            enterPressed = true;
    }

    private void characterState(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_C)
            gamePanel.gameState = GamePanel.GameState.play;

        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            gamePanel.player.selectItem();
        }

        playerInventory(e);
    }

    private void optionsState(KeyEvent e) {

        int maxCommandNumber = switch (gamePanel.ui.subState) {
            case 0  -> 5;
            case 3  -> 1;
            default -> 0;
        };

        switch (e.getKeyCode()) {

            case KeyEvent.VK_ESCAPE -> gamePanel.gameState = GamePanel.GameState.play;
            case KeyEvent.VK_ENTER -> enterPressed = true;

            case KeyEvent.VK_W -> {
                gamePanel.ui.commandNumber--;
                gamePanel.playSoundEffect(9);
                if (gamePanel.ui.commandNumber < 0)
                    gamePanel.ui.commandNumber = maxCommandNumber;
            }

            case KeyEvent.VK_S -> {
                gamePanel.ui.commandNumber++;
                gamePanel.playSoundEffect(9);
                if (gamePanel.ui.commandNumber > maxCommandNumber)
                    gamePanel.ui.commandNumber = 0;
            }

            case KeyEvent.VK_A -> {
                if (gamePanel.ui.subState == 0) {
                    if (gamePanel.ui.commandNumber == 1 && gamePanel.music.volumeScale > 0) {
                        gamePanel.music.volumeScale--;
                        gamePanel.music.checkVolume();
                        gamePanel.playSoundEffect(9);
                    }
                    else if (gamePanel.ui.commandNumber == 2 && gamePanel.soundEffect.volumeScale > 0) {
                        gamePanel.soundEffect.volumeScale--;
                        gamePanel.playSoundEffect(9);
                    }
                }
            }

            case KeyEvent.VK_D -> {
                if (gamePanel.ui.subState == 0) {
                    if (gamePanel.ui.commandNumber == 1 && gamePanel.music.volumeScale < 5) {
                        gamePanel.music.volumeScale++;
                        gamePanel.music.checkVolume();
                        gamePanel.playSoundEffect(9);
                    }
                    else if (gamePanel.ui.commandNumber == 2 && gamePanel.soundEffect.volumeScale < 5) {
                        gamePanel.soundEffect.volumeScale++;
                        gamePanel.playSoundEffect(9);
                    }
                }
            }
        }
    }

    private void gameOverState(KeyEvent e) {

        switch (e.getKeyCode()) {

            case KeyEvent.VK_W -> {
                gamePanel.ui.commandNumber--;
                if (gamePanel.ui.commandNumber < 0)
                    gamePanel.ui.commandNumber = 1;
                gamePanel.playSoundEffect(9);
            }

            case KeyEvent.VK_S -> {
                gamePanel.ui.commandNumber++;
                if (gamePanel.ui.commandNumber > 1)
                    gamePanel.ui.commandNumber = 0;
                gamePanel.playSoundEffect(9);
            }

            case KeyEvent.VK_ENTER -> {
                if (gamePanel.ui.commandNumber == 0) {
                    gamePanel.gameState = GamePanel.GameState.play;
                    gamePanel.resetGame(false);
                    gamePanel.playMusic(0);
                }
                else if (gamePanel.ui.commandNumber == 1) {
                    gamePanel.gameState = GamePanel.GameState.title;
                    gamePanel.resetGame(true);
                }
            }
        }
    }

    private void tradeState(KeyEvent e) {

        if (gamePanel.ui.subState == 0) {

            switch (e.getKeyCode()) {

                case KeyEvent.VK_W -> {
                    gamePanel.ui.commandNumber--;
                    if (gamePanel.ui.commandNumber < 0)
                        gamePanel.ui.commandNumber = 2;
                    gamePanel.playSoundEffect(9);
                }

                case KeyEvent.VK_S -> {
                    gamePanel.ui.commandNumber++;
                    if (gamePanel.ui.commandNumber > 2)
                        gamePanel.ui.commandNumber = 0;
                    gamePanel.playSoundEffect(9);
                }
            }
        }
        else if (gamePanel.ui.subState == 1) {

            npcInventory(e);

            if (e.getKeyCode() == KeyEvent.VK_ESCAPE)
                gamePanel.ui.subState = 0;
        }
        else if (gamePanel.ui.subState == 2) {

            playerInventory(e);

            if (e.getKeyCode() == KeyEvent.VK_ESCAPE)
                gamePanel.ui.subState = 0;
        }

        if (e.getKeyCode() == KeyEvent.VK_ENTER)
            enterPressed = true;
    }

    private void mapState(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_M)
            gamePanel.gameState = GamePanel.GameState.play;
    }

    private void playerInventory(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_W) {
            if (gamePanel.ui.playerSlotRow != 0) {
                gamePanel.ui.playerSlotRow--;
                gamePanel.playSoundEffect(9);
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_S) {
            if (gamePanel.ui.playerSlotRow != 3) {
                gamePanel.ui.playerSlotRow++;
                gamePanel.playSoundEffect(9);
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_A) {
            if (gamePanel.ui.playerSlotColumn != 0) {
                gamePanel.ui.playerSlotColumn--;
                gamePanel.playSoundEffect(9);
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_D) {
            if (gamePanel.ui.playerSlotColumn != 4) {
                gamePanel.ui.playerSlotColumn++;
                gamePanel.playSoundEffect(9);
            }
        }
    }

    private void npcInventory(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_W) {
            if (gamePanel.ui.npcSlotRow != 0) {
                gamePanel.ui.npcSlotRow--;
                gamePanel.playSoundEffect(9);
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_S) {
            if (gamePanel.ui.npcSlotRow != 3) {
                gamePanel.ui.npcSlotRow++;
                gamePanel.playSoundEffect(9);
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_A) {
            if (gamePanel.ui.npcSlotColumn != 0) {
                gamePanel.ui.npcSlotColumn--;
                gamePanel.playSoundEffect(9);
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_D) {
            if (gamePanel.ui.npcSlotColumn != 4) {
                gamePanel.ui.npcSlotColumn++;
                gamePanel.playSoundEffect(9);
            }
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
            case KeyEvent.VK_ENTER -> enterPressed = false;
            case KeyEvent.VK_SPACE -> spacePressed = false;
        }
    }
}
