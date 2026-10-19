package main;

import entity.NPC_OldMan;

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

    public void setNPC() {

        gamePanel.npc[0] = new NPC_OldMan(gamePanel);
        gamePanel.npc[0].worldX = gamePanel.tileSize * 21;
        gamePanel.npc[0].worldY = gamePanel.tileSize * 21;
    }
}
