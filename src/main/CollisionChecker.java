package main;

import entity.Entity;

public class CollisionChecker {

    GamePanel gamePanel;

    public CollisionChecker(GamePanel gamePanel) {

        this.gamePanel = gamePanel;
    }

    public void checkTile(Entity entity) {

        // Calculates the entity's collision boundaries in world coordinates
        int leftX = entity.worldX + entity.solidArea.x;
        int rightX = leftX + entity.solidArea.width;
        int topY = entity.worldY + entity.solidArea.y;
        int bottomY = topY + entity.solidArea.height;

        // Converts the collision boundaries into tile row and column indices
        int leftColumn = leftX / gamePanel.tileSize;
        int rightColumn = rightX / gamePanel.tileSize;
        int topRow = topY / gamePanel.tileSize;
        int bottomRow = bottomY / gamePanel.tileSize;

        int tile1, tile2;

        // Use a temporal direction when it's being knock backed
        String direction = entity.direction;

        if(entity.knockBack)
            direction = entity.knockBackDirection;

        // Checks the two tiles immediately ahead of the entity
        switch (entity.direction) {
            case "up" -> {
                topRow = (topY - entity.speed) / gamePanel.tileSize;
                tile1 = gamePanel.tileManager.mapTileNumber[gamePanel.currentMap][leftColumn][topRow];
                tile2 = gamePanel.tileManager.mapTileNumber[gamePanel.currentMap][rightColumn][topRow];
            }
            case "down" -> {
                bottomRow = (bottomY + entity.speed) / gamePanel.tileSize;
                tile1 = gamePanel.tileManager.mapTileNumber[gamePanel.currentMap][leftColumn][bottomRow];
                tile2 = gamePanel.tileManager.mapTileNumber[gamePanel.currentMap][rightColumn][bottomRow];
            }
            case "left" -> {
                leftColumn = (leftX - entity.speed) / gamePanel.tileSize;
                tile1 = gamePanel.tileManager.mapTileNumber[gamePanel.currentMap][leftColumn][topRow];
                tile2 = gamePanel.tileManager.mapTileNumber[gamePanel.currentMap][leftColumn][bottomRow];
            }
            case "right" -> {
                rightColumn = (rightX + entity.speed) / gamePanel.tileSize;
                tile1 = gamePanel.tileManager.mapTileNumber[gamePanel.currentMap][rightColumn][topRow];
                tile2 = gamePanel.tileManager.mapTileNumber[gamePanel.currentMap][rightColumn][bottomRow];
            }
            default -> { return; }
        }

        // Blocks movement if either tile ahead has collision enabled
        if (gamePanel.tileManager.tile[tile1].collision || gamePanel.tileManager.tile[tile2].collision)
            entity.collisionOn = true;
    }

    public int checkObject(Entity entity, boolean player) {

        int index = 999;

        // Use a temporal direction when it's being knock backed
        String direction = entity.direction;

        if(entity.knockBack)
            direction = entity.knockBackDirection;

        for (int i = 0; i < gamePanel.object[1].length; i++) {
            if (gamePanel.object[gamePanel.currentMap][i] != null) {

                // Calculates the entity's and object's collision areas in world coordinates
                entity.solidArea.x += entity.worldX;
                entity.solidArea.y += entity.worldY;
                gamePanel.object[gamePanel.currentMap][i].solidArea.x += gamePanel.object[gamePanel.currentMap][i].worldX;
                gamePanel.object[gamePanel.currentMap][i].solidArea.y += gamePanel.object[gamePanel.currentMap][i].worldY;

                // Moves the entity's collision area in its current direction
                switch (direction) {
                    case "up"    -> entity.solidArea.y -= entity.speed;
                    case "down"  -> entity.solidArea.y += entity.speed;
                    case "left"  -> entity.solidArea.x -= entity.speed;
                    case "right" -> entity.solidArea.x += entity.speed;
                }

                // Detects intersections and handles collision and player interaction
                if (entity.solidArea.intersects(gamePanel.object[gamePanel.currentMap][i].solidArea)) {
                    if (gamePanel.object[gamePanel.currentMap][i].collision)
                        entity.collisionOn = true;
                    if (player)
                        index = i;
                }

                // Restores both collision areas to their original local coordinates
                entity.solidArea.x = entity.solidAreaDefaultX;
                entity.solidArea.y = entity.solidAreaDefaultY;
                gamePanel.object[gamePanel.currentMap][i].solidArea.x = gamePanel.object[gamePanel.currentMap][i].solidAreaDefaultX;
                gamePanel.object[gamePanel.currentMap][i].solidArea.y = gamePanel.object[gamePanel.currentMap][i].solidAreaDefaultY;
            }
        }

        return index;
    }

    // NPC/Monster
    public int checkEntity(Entity entity, Entity[][] target) {

        int index = 999;

        // Use a temporal direction when it's being knock backed
        String direction = entity.direction;

        if(entity.knockBack)
            direction = entity.knockBackDirection;

        for (int i = 0; i < target[1].length; i++) {
            if (target[gamePanel.currentMap][i] == null) continue;

            // Converts collision areas to world coordinates
            entity.solidArea.x += entity.worldX;
            entity.solidArea.y += entity.worldY;
            target[gamePanel.currentMap][i].solidArea.x += target[gamePanel.currentMap][i].worldX;
            target[gamePanel.currentMap][i].solidArea.y += target[gamePanel.currentMap][i].worldY;

            // Moves the entity's collision area in its current direction
            switch (direction) {
                case "up"    -> entity.solidArea.y -= entity.speed;
                case "down"  -> entity.solidArea.y += entity.speed;
                case "left"  -> entity.solidArea.x -= entity.speed;
                case "right" -> entity.solidArea.x += entity.speed;
            }

            // Detects collisions and records the target index
            if (entity.solidArea.intersects(target[gamePanel.currentMap][i].solidArea)) {
                if (target[gamePanel.currentMap][i] != entity) {
                    entity.collisionOn = true;
                    index = i;
                }
            }

            // Restores the original collision areas
            entity.solidArea.setLocation(entity.solidAreaDefaultX, entity.solidAreaDefaultY);
            target[gamePanel.currentMap][i].solidArea.setLocation(target[gamePanel.currentMap][i].solidAreaDefaultX, target[gamePanel.currentMap][i].solidAreaDefaultY);
        }

        return index;
    }

    public boolean checkPlayer(Entity entity) {

        boolean contactPlayer = false;

        // Converts collision areas to world coordinates
        entity.solidArea.x += entity.worldX;
        entity.solidArea.y += entity.worldY;
        gamePanel.player.solidArea.x += gamePanel.player.worldX;
        gamePanel.player.solidArea.y += gamePanel.player.worldY;

        // Moves the entity's collision area in its current direction
        switch (entity.direction) {
            case "up"    -> entity.solidArea.y -= entity.speed;
            case "down"  -> entity.solidArea.y += entity.speed;
            case "left"  -> entity.solidArea.x -= entity.speed;
            case "right" -> entity.solidArea.x += entity.speed;
        }

        // Detects collision with the player
        if (entity.solidArea.intersects(gamePanel.player.solidArea)) {
            entity.collisionOn = true;
            contactPlayer = true;
        }

        // Restores the original collision areas
        entity.solidArea.setLocation(entity.solidAreaDefaultX, entity.solidAreaDefaultY);
        gamePanel.player.solidArea.setLocation(gamePanel.player.solidAreaDefaultX, gamePanel.player.solidAreaDefaultY);

        return contactPlayer;
    }
}
