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

        // gamePanel.object[0] = new OBJECT_Key(gamePanel);
        // gamePanel.object[0].worldX = 23 * gamePanel.tileSize;
        // gamePanel.object[0].worldY = 7 * gamePanel.tileSize;
    }
}
