package main;

import java.awt.*;

public class EventHandler {

    GamePanel gamePanel;
    Rectangle eventRectangle;
    int eventRectangleDefaultX, eventRectangleDefaultY;

    public EventHandler(GamePanel gamePanel) {

        this.gamePanel = gamePanel;

        // Event triggerer rectangle size
        eventRectangle = new Rectangle();
        eventRectangle.x = 23;
        eventRectangle.y = 23;
        eventRectangle.width = 2;
        eventRectangle.height = 2;
        eventRectangleDefaultX = eventRectangle.x;
        eventRectangleDefaultY = eventRectangle.y;
    }

    public void checkEvent() {

        if (hit(27, 16, "right"))
            damagePit(GamePanel.GameState.dialogue);

        if (hit(23, 12, "up"))
            healingPool(GamePanel.GameState.dialogue);
    }

    public boolean hit(int eventColumn, int eventRow, String requiredDirection) {

        boolean hit = false;

        // Get player's current solidArea position
        gamePanel.player.solidArea.x = gamePanel.player.worldX + gamePanel.player.solidArea.x;
        gamePanel.player.solidArea.y = gamePanel.player.worldY + gamePanel.player.solidArea.y;

        // Get event rectangle's solidArea position
        eventRectangle.x = eventColumn * gamePanel.tileSize + eventRectangle.x;
        eventRectangle.y = eventRow * gamePanel.tileSize + eventRectangle.y;

        // Check collision
        if (gamePanel.player.solidArea.intersects(eventRectangle)) {

            if (gamePanel.player.direction.equals(requiredDirection) || requiredDirection.equals("any"))
                hit = true;
        }

        gamePanel.player.solidArea.x = gamePanel.player.solidAreaDefaultX;
        gamePanel.player.solidArea.y = gamePanel.player.solidAreaDefaultY;

        eventRectangle.x = eventRectangleDefaultX;
        eventRectangle.y = eventRectangleDefaultY;

        return hit;
    }

    public void damagePit(GamePanel.GameState gameState) {

        gamePanel.gameState = gameState;
        gamePanel.ui.currentDialogue = "You fall into a pit!";
        gamePanel.player.life -= 1;
    }

    public void healingPool(GamePanel.GameState gameState) {

        if (gamePanel.keyHandler.enterPressed) {

            gamePanel.gameState = gameState;
            gamePanel.ui.currentDialogue = "You drink the water.\nYour life has been recovered.";
            gamePanel.player.life = gamePanel.player.maxLife;
        }
    }
}
