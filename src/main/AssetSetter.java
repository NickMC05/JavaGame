package main;

import object.OBJECT_Boots;
import object.OBJECT_Chest;
import object.OBJECT_Door;
import object.OBJECT_Key;

public class AssetSetter {

    GamePanel gamePanel;

    public AssetSetter(GamePanel gamePanel) {

        this.gamePanel = gamePanel;
    }

    public void setObject() {

        // TODO: make this less hardcoded

        gamePanel.object[0] = new OBJECT_Key(gamePanel);
        gamePanel.object[0].worldX = 23 * gamePanel.tileSize;
        gamePanel.object[0].worldY = 7 * gamePanel.tileSize;

        gamePanel.object[1] = new OBJECT_Key(gamePanel);
        gamePanel.object[1].worldX = 23 * gamePanel.tileSize;
        gamePanel.object[1].worldY = 40 * gamePanel.tileSize;

        gamePanel.object[2] = new OBJECT_Key(gamePanel);
        gamePanel.object[2].worldX = 38 * gamePanel.tileSize;
        gamePanel.object[2].worldY = 8 * gamePanel.tileSize;

        gamePanel.object[3] = new OBJECT_Door(gamePanel);
        gamePanel.object[3].worldX = 10 * gamePanel.tileSize;
        gamePanel.object[3].worldY = 11 * gamePanel.tileSize;

        gamePanel.object[4] = new OBJECT_Door(gamePanel);
        gamePanel.object[4].worldX = 8 * gamePanel.tileSize;
        gamePanel.object[4].worldY = 28 * gamePanel.tileSize;

        gamePanel.object[5] = new OBJECT_Door(gamePanel);
        gamePanel.object[5].worldX = 12 * gamePanel.tileSize;
        gamePanel.object[5].worldY = 22 * gamePanel.tileSize;

        gamePanel.object[6] = new OBJECT_Chest(gamePanel);
        gamePanel.object[6].worldX = 10 * gamePanel.tileSize;
        gamePanel.object[6].worldY = 7 * gamePanel.tileSize;

        gamePanel.object[7] = new OBJECT_Boots(gamePanel);
        gamePanel.object[7].worldX = 37 * gamePanel.tileSize;
        gamePanel.object[7].worldY = 42 * gamePanel.tileSize;
    }
}
