package main;

import data.Progress;
import entity.Entity;

import java.awt.*;

public class EventHandler {

    GamePanel gamePanel;
    EventRectangle eventRectangle[][][];
    Entity eventMaster;

    int previousEventX, previousEventY;
    boolean canTouchEvent = true;
    int temporaryMap, temporaryColumn, temporaryRow;

    public EventHandler(GamePanel gamePanel) {

        this.gamePanel = gamePanel;
        eventRectangle = new EventRectangle[gamePanel.maxMap][gamePanel.maxWorldColumns][gamePanel.maxWorldRows];
        eventMaster = new Entity(gamePanel);

        int map = 0;
        int column = 0;
        int row = 0;
        while (map < gamePanel.maxMap && column < gamePanel.maxWorldColumns && row < gamePanel.maxWorldRows) {

            // Event triggerer rectangle size
            eventRectangle[map][column][row] = new EventRectangle();
            eventRectangle[map][column][row].x = 20;
            eventRectangle[map][column][row].y = 20;
            eventRectangle[map][column][row].width = 8;
            eventRectangle[map][column][row].height = 8;
            eventRectangle[map][column][row].eventRectangleDefaultX = eventRectangle[map][column][row].x;
            eventRectangle[map][column][row].eventRectangleDefaultY = eventRectangle[map][column][row].y;

            column++;
            if (column == gamePanel.maxWorldColumns) {
                column = 0;
                row++;
                if (row == gamePanel.maxWorldRows) {
                    row = 0;
                    map++;
                }
            }
        }

        setDialogue();
    }

    public void setDialogue() {

        eventMaster.dialogues[0][0] = "You fall into a pit!";

        eventMaster.dialogues[1][0] = "You drink the water.\nYour life has been recovered.\n(The progress has been saved)";

        eventMaster.dialogues[1][1] = "The water tastes better than Aqua.";
    }

    public void checkEvent() {

        // Check if the player character is more than 1 tile away from the last event
        int xDistance = Math.abs(gamePanel.player.worldX - previousEventX);
        int yDistance = Math.abs(gamePanel.player.worldY - previousEventY);
        int distance = Math.max(xDistance, yDistance);

        if (distance > gamePanel.tileSize)
            canTouchEvent = true;

        if (canTouchEvent) {

            // Pit
            if (hit(0, 27, 16, "right"))    damagePit(GamePanel.GameState.dialogue);
            else if (hit(0, 23, 19, "any")) damagePit(GamePanel.GameState.dialogue);

            // Healing pool
            else if (hit(0, 23, 12, "up"))  healingPool(GamePanel.GameState.dialogue);

            // Map transition
            else if (hit(0, 10, 39, "any")) teleport(1, 12, 12, GamePanel.Area.indoor ); // To the merchant's house
            else if (hit(1, 12, 13, "any")) teleport(0, 10, 39, GamePanel.Area.outside); // To outside
            else if (hit(0, 12, 9 , "any")) teleport(2, 9 , 41, GamePanel.Area.dungeon); // To the dungeon
            else if (hit(2, 9 , 41, "any")) teleport(0, 12, 9 , GamePanel.Area.outside); // To outside
            else if (hit(2, 8 , 7 , "any")) teleport(3, 26, 41, GamePanel.Area.dungeon); // To B2
            else if (hit(3, 26, 41, "any")) teleport(2, 8 , 7 , GamePanel.Area.dungeon); // To B1

            // Merchant
            else if (hit(1, 12, 9, "up"))   speak(gamePanel.npc[1][0]);

            // Boss
            else if (hit(3, 25, 27, "any")) skeletonLord();
        }
    }

    private boolean hit(int map, int column, int row, String requiredDirection) {

        boolean hit = false;

        if (map == gamePanel.currentMap) {

            // Get player's current solidArea position
            gamePanel.player.solidArea.x = gamePanel.player.worldX + gamePanel.player.solidArea.x;
            gamePanel.player.solidArea.y = gamePanel.player.worldY + gamePanel.player.solidArea.y;

            // Get event rectangle's solidArea position
            eventRectangle[map][column][row].x = column * gamePanel.tileSize + eventRectangle[map][column][row].x;
            eventRectangle[map][column][row].y = row * gamePanel.tileSize + eventRectangle[map][column][row].y;

            // Check collision
            if (gamePanel.player.solidArea.intersects(eventRectangle[map][column][row]) && !eventRectangle[map][column][row].eventDone) {

                if (gamePanel.player.direction.equals(requiredDirection) || requiredDirection.equals("any")) {

                    hit = true;

                    previousEventX = gamePanel.player.worldX;
                    previousEventY = gamePanel.player.worldY;
                }
            }

            gamePanel.player.solidArea.x = gamePanel.player.solidAreaDefaultX;
            gamePanel.player.solidArea.y = gamePanel.player.solidAreaDefaultY;

            eventRectangle[map][column][row].x = eventRectangle[map][column][row].eventRectangleDefaultX;
            eventRectangle[map][column][row].y = eventRectangle[map][column][row].eventRectangleDefaultY;
        }

        return hit;
    }

    private void damagePit(GamePanel.GameState gameState) {

        gamePanel.gameState = gameState;
        gamePanel.playSoundEffect(6);
        eventMaster.startDialogue(eventMaster, 0);
        gamePanel.player.life -= 1;

        canTouchEvent = false;
    }

    private void healingPool(GamePanel.GameState gameState) {

        if (gamePanel.keyHandler.enterPressed) {

            gamePanel.gameState = gameState;
            gamePanel.player.attackCancelled = true;
            gamePanel.playSoundEffect(2);
            eventMaster.startDialogue(eventMaster, 1);
            gamePanel.player.life = gamePanel.player.maxLife;
            gamePanel.player.mana = gamePanel.player.maxMana;
            gamePanel.assetSetter.setMonster();
            gamePanel.saveLoad.save();
        }
    }

    private void teleport(int map, int column, int row, GamePanel.Area area) {

        gamePanel.gameState = GamePanel.GameState.transition;
        gamePanel.nextArea = area;
        temporaryMap = map;
        temporaryColumn = column;
        temporaryRow = row;
        canTouchEvent = false;
        gamePanel.playSoundEffect(13);
    }

    private void speak(Entity entity) {

        if (gamePanel.keyHandler.enterPressed) {
            gamePanel.gameState = GamePanel.GameState.dialogue;
            gamePanel.player.attackCancelled = true;
            entity.speak();
        }
    }

    public void skeletonLord() {

        if (!gamePanel.bossBattleOn && !Progress.skeletonLordDefeated) {

            gamePanel.gameState = GamePanel.GameState.cutscene;
            gamePanel.cutsceneManager.currentScene = CutsceneManager.Scene.skeletonLord;
        }
    }
}
