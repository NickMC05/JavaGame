package main;

import entity.PlayerDummy;
import monster.MONSTER_SkeletonLord;
import object.obstacle.OBJECT_Door_Iron;
import object.pickupOnly.OBJECT_BlueHeart;

import java.awt.*;

public class CutsceneManager {

    GamePanel gamePanel;
    Graphics2D graphics2D;

    public enum Scene {

        NA,
        skeletonLord,
        ending
    }
    public Scene currentScene = Scene.NA;
    public int scenePhase;

    int counter = 0;
    float alpha = 0f;
    int y;
    String endCredit;

    public CutsceneManager(GamePanel gp) {

        this.gamePanel = gp;

        endCredit = "A goofy game made by Nick_MC\n\n\n"
                + "Programmer:\n"
                + "Nick_MC\n\n"
                + "Special thanks to:\n"
                + "RyiSnow\n\n"
                + "Thanks for playing!";
    }

    public void draw(Graphics2D g2) {

        this.graphics2D = g2;

        switch (currentScene) {

            case skeletonLord -> scene_skeletonLord();
            case ending -> scene_ending();
        }
    }

    public void scene_skeletonLord() {

        if (scenePhase == 0) {

            gamePanel.bossBattleOn = true;

            // Shut the iron door
            for (int i = 0; i < gamePanel.object[1].length; i++) {

                if (gamePanel.object[gamePanel.currentMap][i] == null) {
                    gamePanel.object[gamePanel.currentMap][i] = new OBJECT_Door_Iron(gamePanel);
                    gamePanel.object[gamePanel.currentMap][i].worldX = gamePanel.tileSize*25;
                    gamePanel.object[gamePanel.currentMap][i].worldY = gamePanel.tileSize*28;
                    gamePanel.object[gamePanel.currentMap][i].temp = true;
                    gamePanel.playSoundEffect(20);
                    break;
                }
            }

            // Search a vacant slot for the dummy
            for (int i = 0; i < gamePanel.npc[1].length; i++) {

                if (gamePanel.npc[gamePanel.currentMap][i] == null) {
                    gamePanel.npc[gamePanel.currentMap][i] = new PlayerDummy(gamePanel);
                    gamePanel.npc[gamePanel.currentMap][i].worldX = gamePanel.player.worldX;
                    gamePanel.npc[gamePanel.currentMap][i].worldY = gamePanel.player.worldY;
                    gamePanel.npc[gamePanel.currentMap][i].direction = gamePanel.player.direction;
                    break;
                }
            }

            gamePanel.player.drawing = false;
            scenePhase++;
        }

        switch (scenePhase) {

            case 1 -> {

                gamePanel.player.worldY -= 2;

                if (gamePanel.player.worldY < gamePanel.tileSize * 16)
                    scenePhase++;
            }

            case 2 -> {

                // Search the boss
                for (int i = 0; i < gamePanel.monster[1].length; i++) {

                    if (gamePanel.monster[gamePanel.currentMap][i] != null &&
                            gamePanel.monster[gamePanel.currentMap][i].name == MONSTER_SkeletonLord.monsterName) {

                        gamePanel.monster[gamePanel.currentMap][i].sleep = false;
                        gamePanel.ui.npc = gamePanel.monster[gamePanel.currentMap][i];

                        scenePhase++;
                        break;
                    }
                }
            }

            case 3 -> {

                // The boss speaks
                gamePanel.ui.drawDialogueScreen();
            }

            case 4 -> {

                // Return to the player

                // Search the dummy
                for(int i = 0; i < gamePanel.npc[1].length; i++) {

                    if (gamePanel.npc[gamePanel.currentMap][i] != null &&
                            gamePanel.npc[gamePanel.currentMap][i].name.equals(PlayerDummy.npcName)) {

                        // Reset the player position
                        gamePanel.player.worldX = gamePanel.npc[gamePanel.currentMap][i].worldX;
                        gamePanel.player.worldY = gamePanel.npc[gamePanel.currentMap][i].worldY;

                        // Delete the dummy
                        gamePanel.npc[gamePanel.currentMap][i] = null;
                        break;
                    }
                }

                // Start drawing the player
                gamePanel.player.drawing = true;

                // Reset
                currentScene = Scene.NA;
                scenePhase = 0;
                gamePanel.gameState = GamePanel.GameState.play;

                // Change the music
                gamePanel.stopMusic();
                gamePanel.playMusic(22);
            }
        }
    }

    public void scene_ending() {

        switch (scenePhase) {

            case 0 -> {

                gamePanel.stopMusic();
                gamePanel.ui.npc = new OBJECT_BlueHeart(gamePanel);
                scenePhase++;
            }

            case 1 -> {

                // Display dialogues
                gamePanel.ui.drawDialogueScreen();
            }

            case 2 -> {

                // Play the fanfare
                gamePanel.playSoundEffect(4);
                scenePhase++;
            }

            case 3 -> {

                // Wait until the sound effect ends
                if (counterReached(300))
                    scenePhase++;
            }

            case 4 -> {

                // The screen gets darker
                alpha = Math.min(alpha + 0.005f, 1f);
                drawBlackBackground(alpha);

                if (alpha == 1f) {

                    alpha = 0f;
                    scenePhase++;
                }
            }

            case 5 -> {

                drawBlackBackground(1f);

                if (alpha == 1f) {

                    alpha = 0f;
                    scenePhase++;
                }

                String text = "After the epic battle against the skinny skeleton lord,\n"
                                + "the boy finally goes home.\n"
                                + "But this is not the end of his journey.\n"
                                + "His homework paper awaits.";

                drawString(alpha, 38f, 200, text, 70);

                if (counterReached(600)) {

                    gamePanel.stopMusic();
                    gamePanel.playMusic(0);
                    scenePhase++;
                }
            }

            case 6 -> {

                drawBlackBackground(1f);

                drawString(1f, 120f, gamePanel.screenHeight/2, "Goofy Adventure", 40);

                if (counterReached(480))
                    scenePhase++;
            }

            case 7 -> {

                drawBlackBackground(1f);

                y = gamePanel.screenHeight / 2;
                drawString(1f, 38f, y, endCredit, 40);

                if (counterReached(480))
                    scenePhase++;
            }

            case 8 -> {

                drawBlackBackground(1f);

                // Scrolling the credit
                y--;
                drawString(1f, 38f, y, endCredit, 40);
            }
        }
    }

    public boolean counterReached(int target) {

        boolean counterReached = false;

        counter++;

        if (counter > target) {

            counterReached = true;
            counter = 0;
        }

        return counterReached;
    }

    public void drawBlackBackground(float alpha) {

        graphics2D.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
        graphics2D.setColor(Color.black);
        graphics2D.fillRect(0, 0, gamePanel.screenWidth, gamePanel.screenHeight);
        graphics2D.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
    }

    public void drawString(float alpha, float fontSize, int y, String text, int lineHeight) {

        graphics2D.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
        graphics2D.setColor(Color.white);
        graphics2D.setFont(graphics2D.getFont().deriveFont(fontSize));

        for (String line: text.split("\n")) {

            int x = gamePanel.ui.getXforCenteredText(line);
            graphics2D.drawString(line, x, y);
            y += lineHeight;
        }

        graphics2D.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
    }
}
