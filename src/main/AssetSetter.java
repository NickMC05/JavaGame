package main;

import entity.NPC_OldMan;
import monster.MONSTER_GreenSlime;
import object.OBJECT_Door;

public class AssetSetter {

    GamePanel gamePanel;

    public AssetSetter(GamePanel gamePanel) {

        this.gamePanel = gamePanel;
    }

    public void setObject() {

        // gamePanel.object[0] = new OBJECT_Door(gamePanel);
        // gamePanel.object[0].worldX = gamePanel.tileSize * 21;
        // gamePanel.object[0].worldY = gamePanel.tileSize * 22;
    }

    public void setNPC() {

        gamePanel.npc[0] = new NPC_OldMan(gamePanel);
        gamePanel.npc[0].worldX = gamePanel.tileSize * 21;
        gamePanel.npc[0].worldY = gamePanel.tileSize * 21;

        // Testing

        // gamePanel.npc[0] = new NPC_OldMan(gamePanel);
        // gamePanel.npc[0].worldX = gamePanel.tileSize * 9;
        // gamePanel.npc[0].worldY = gamePanel.tileSize * 10;
    }

    public void setMonster() {

        gamePanel.monster[0] = new MONSTER_GreenSlime(gamePanel);
        gamePanel.monster[0].worldX = gamePanel.tileSize * 23;
        gamePanel.monster[0].worldY = gamePanel.tileSize * 36;

        gamePanel.monster[1] = new MONSTER_GreenSlime(gamePanel);
        gamePanel.monster[1].worldX = gamePanel.tileSize * 23;
        gamePanel.monster[1].worldY = gamePanel.tileSize * 37;

        // Testing

        // gamePanel.monster[0] = new MONSTER_GreenSlime(gamePanel);
        // gamePanel.monster[0].worldX = gamePanel.tileSize * 11;
        // gamePanel.monster[0].worldY = gamePanel.tileSize * 10;

        // gamePanel.monster[1] = new MONSTER_GreenSlime(gamePanel);
        // gamePanel.monster[1].worldX = gamePanel.tileSize * 11;
        // gamePanel.monster[1].worldY = gamePanel.tileSize * 11;
    }
}
