package main;

import java.awt.*;

public class EventHandler {

    GamePanel gamePanel;
    EventRectangle eventRectangle[][];

    int previousEventX, previousEventY;
    boolean canTouchEvent = true;

    public EventHandler(GamePanel gamePanel) {

        this.gamePanel = gamePanel;

        eventRectangle = new EventRectangle[gamePanel.maxWorldColumns][gamePanel.maxWorldRows];

        int column = 0;
        int row = 0;
        while (column < gamePanel.maxWorldColumns && row < gamePanel.maxWorldRows) {

            // Event triggerer rectangle size
            eventRectangle[column][row] = new EventRectangle();
            eventRectangle[column][row].x = 20;
            eventRectangle[column][row].y = 20;
            eventRectangle[column][row].width = 8;
            eventRectangle[column][row].height = 8;
            eventRectangle[column][row].eventRectangleDefaultX = eventRectangle[column][row].x;
            eventRectangle[column][row].eventRectangleDefaultY = eventRectangle[column][row].y;

            column++;
            if (column == gamePanel.maxWorldColumns) {
                column = 0;
                row++;
            }
        }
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
            if (hit(27, 16, "right")) damagePit(27, 16, GamePanel.GameState.dialogue);
            if (hit(23, 19, "any"))   damagePit(27, 16, GamePanel.GameState.dialogue);

            // Healing pool
            if (hit(23, 12, "up"))    healingPool(23, 12, GamePanel.GameState.dialogue);
        }
    }

    public boolean hit(int column, int row, String requiredDirection) {

        boolean hit = false;

        // Get player's current solidArea position
        gamePanel.player.solidArea.x = gamePanel.player.worldX + gamePanel.player.solidArea.x;
        gamePanel.player.solidArea.y = gamePanel.player.worldY + gamePanel.player.solidArea.y;

        // Get event rectangle's solidArea position
        eventRectangle[column][row].x = column * gamePanel.tileSize + eventRectangle[column][row].x;
        eventRectangle[column][row].y = row * gamePanel.tileSize + eventRectangle[column][row].y;

        // Check collision
        if (gamePanel.player.solidArea.intersects(eventRectangle[column][row]) && !eventRectangle[column][row].eventDone) {

            if (gamePanel.player.direction.equals(requiredDirection) || requiredDirection.equals("any")) {

                hit = true;

                previousEventX = gamePanel.player.worldX;
                previousEventY = gamePanel.player.worldY;
            }
        }

        gamePanel.player.solidArea.x = gamePanel.player.solidAreaDefaultX;
        gamePanel.player.solidArea.y = gamePanel.player.solidAreaDefaultY;

        eventRectangle[column][row].x = eventRectangle[column][row].eventRectangleDefaultX;
        eventRectangle[column][row].y = eventRectangle[column][row].eventRectangleDefaultY;

        return hit;
    }

    public void damagePit(int column, int row, GamePanel.GameState gameState) {

        gamePanel.gameState = gameState;
        gamePanel.playSoundEffect(6);
        gamePanel.ui.currentDialogue = "You fall into a pit!";
        gamePanel.player.life -= 1;

        // One-time event only
        // eventRectangle[column][row].eventDone = true;

        canTouchEvent = false;
    }

    public void healingPool(int column, int row, GamePanel.GameState gameState) {

        if (gamePanel.keyHandler.enterPressed) {

            gamePanel.gameState = gameState;
            gamePanel.player.attackCancelled = true;
            gamePanel.playSoundEffect(2);
            gamePanel.ui.currentDialogue = "You drink the water.\nYour life has been recovered.";
            gamePanel.player.life = gamePanel.player.maxLife;
            gamePanel.player.mana = gamePanel.player.maxMana;
            gamePanel.assetSetter.setMonster();
        }
    }
}
