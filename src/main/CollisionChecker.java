package main;

import entity.Entity;

public class CollisionChecker {

    GamePanel gamePanel;

    public CollisionChecker(GamePanel gamePanel) {

        this.gamePanel = gamePanel;
    }

    public void checkTile(Entity entity) {

        // Get the coordinates
        int entityLeftWorldX = entity.worldX + entity.solidArea.x;
        int entityRightWorldX = entity.worldX + entity.solidArea.x + entity.solidArea.width;
        int entityTopWorldY = entity.worldY + entity.solidArea.y;
        int entityBottomWorldY = entity.worldY + entity.solidArea.y + entity.solidArea.height;

        // Get the column/row numbers
        int entityLeftColumn = entityLeftWorldX / gamePanel.tileSize;
        int entityRightColumn = entityRightWorldX / gamePanel.tileSize;
        int entityTopRow = entityTopWorldY / gamePanel.tileSize;
        int entityBottomRow = entityBottomWorldY / gamePanel.tileSize;

        int tileNumber1, tileNumber2;

        // Get tile
        switch (entity.direction) {

            case "up":

                entityTopRow = (entityTopWorldY - entity.speed) / gamePanel.tileSize;
                tileNumber1 = gamePanel.tileManager.mapTileNumber[entityLeftColumn][entityTopRow];
                tileNumber2 = gamePanel.tileManager.mapTileNumber[entityRightColumn][entityTopRow];
                
                if (gamePanel.tileManager.tile[tileNumber1].collision ||
                        gamePanel.tileManager.tile[tileNumber2].collision) {

                    entity.collisionOn = true;
                }

                break;

            case "down":
                
                entityBottomRow = (entityBottomWorldY + entity.speed) / gamePanel.tileSize;
                tileNumber1 = gamePanel.tileManager.mapTileNumber[entityLeftColumn][entityBottomRow];
                tileNumber2 = gamePanel.tileManager.mapTileNumber[entityRightColumn][entityBottomRow];

                if (gamePanel.tileManager.tile[tileNumber1].collision ||
                        gamePanel.tileManager.tile[tileNumber2].collision) {

                    entity.collisionOn = true;
                }

                break;

            case "left":
                
                entityLeftColumn = (entityLeftWorldX - entity.speed) / gamePanel.tileSize;
                tileNumber1 = gamePanel.tileManager.mapTileNumber[entityLeftColumn][entityTopRow];
                tileNumber2 = gamePanel.tileManager.mapTileNumber[entityLeftColumn][entityBottomRow];

                if (gamePanel.tileManager.tile[tileNumber1].collision ||
                        gamePanel.tileManager.tile[tileNumber2].collision) {

                    entity.collisionOn = true;
                }

                break;

            case "right":

                entityRightColumn = (entityRightWorldX + entity.speed) / gamePanel.tileSize;
                tileNumber1 = gamePanel.tileManager.mapTileNumber[entityRightColumn][entityTopRow];
                tileNumber2 = gamePanel.tileManager.mapTileNumber[entityRightColumn][entityBottomRow];

                if (gamePanel.tileManager.tile[tileNumber1].collision ||
                        gamePanel.tileManager.tile[tileNumber2].collision) {

                    entity.collisionOn = true;
                }

                break;
        }
    }
}
