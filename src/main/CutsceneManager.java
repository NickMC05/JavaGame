package main;

import entity.PlayerDummy;
import monster.MONSTER_SkeletonLord;
import object.obstacle.OBJECT_Door_Iron;

import java.awt.*;

public class CutsceneManager {

    GamePanel gamePanel;
    Graphics2D graphics2D;
    public int sceneNum;
    public int scenePhase;

    public CutsceneManager(GamePanel gp) {

        this.gamePanel = gp;
    }

    public void draw(Graphics2D g2) {

        this.graphics2D = g2;

        switch (sceneNum) {

            case 1 -> scene_skeletonLord();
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
                sceneNum = 0;
                scenePhase = 0;
                gamePanel.gameState = GamePanel.GameState.play;

                // Change the music
                gamePanel.stopMusic();
                gamePanel.playMusic(22);
            }

        }
    }
}
