package main;

import entity.NPC_OldMan;
import monster.MONSTER_GreenSlime;
import object.consumable.OBJECT_Potion_Red;
import object.pickupOnly.OBJECT_Coin_Bronze;
import object.pickupOnly.OBJECT_Heart;
import object.pickupOnly.OBJECT_ManaCrystal;
import object.shields.OBJECT_Shield_Blue;
import object.weapons.OBJECT_Axe;
import tile_interactive.INTERACTIVETILE_DryTree;

public class AssetSetter {

    GamePanel gamePanel;

    public AssetSetter(GamePanel gamePanel) {

        this.gamePanel = gamePanel;
    }

    public void setObject() {

        int index = 0;

        gamePanel.object[index] = new OBJECT_Coin_Bronze(gamePanel);
        gamePanel.object[index].worldX = gamePanel.tileSize * 25;
        gamePanel.object[index].worldY = gamePanel.tileSize * 23;
        index++;

        gamePanel.object[index] = new OBJECT_Coin_Bronze(gamePanel);
        gamePanel.object[index].worldX = gamePanel.tileSize * 21;
        gamePanel.object[index].worldY = gamePanel.tileSize * 19;
        index++;

        gamePanel.object[index] = new OBJECT_Coin_Bronze(gamePanel);
        gamePanel.object[index].worldX = gamePanel.tileSize * 26;
        gamePanel.object[index].worldY = gamePanel.tileSize * 21;
        index++;

        gamePanel.object[index] = new OBJECT_Axe(gamePanel);
        gamePanel.object[index].worldX = gamePanel.tileSize * 33;
        gamePanel.object[index].worldY = gamePanel.tileSize * 21;
        index++;

        gamePanel.object[index] = new OBJECT_Shield_Blue(gamePanel);
        gamePanel.object[index].worldX = gamePanel.tileSize * 35;
        gamePanel.object[index].worldY = gamePanel.tileSize * 21;
        index++;

        gamePanel.object[index] = new OBJECT_Potion_Red(gamePanel);
        gamePanel.object[index].worldX = gamePanel.tileSize * 22;
        gamePanel.object[index].worldY = gamePanel.tileSize * 27;
        index++;

        gamePanel.object[index] = new OBJECT_Heart(gamePanel);
        gamePanel.object[index].worldX = gamePanel.tileSize * 22;
        gamePanel.object[index].worldY = gamePanel.tileSize * 29;
        index++;

        gamePanel.object[index] = new OBJECT_ManaCrystal(gamePanel);
        gamePanel.object[index].worldX = gamePanel.tileSize * 22;
        gamePanel.object[index].worldY = gamePanel.tileSize * 31;
    }

    public void setNPC() {

        gamePanel.npc[0] = new NPC_OldMan(gamePanel);
        gamePanel.npc[0].worldX = gamePanel.tileSize * 21;
        gamePanel.npc[0].worldY = gamePanel.tileSize * 21;
    }

    public void setMonster() {

        int index = 0;

        gamePanel.monster[index] = new MONSTER_GreenSlime(gamePanel);
        gamePanel.monster[index].worldX = gamePanel.tileSize * 23;
        gamePanel.monster[index].worldY = gamePanel.tileSize * 36;
        index++;

        gamePanel.monster[index] = new MONSTER_GreenSlime(gamePanel);
        gamePanel.monster[index].worldX = gamePanel.tileSize * 23;
        gamePanel.monster[index].worldY = gamePanel.tileSize * 37;
        index++;

        gamePanel.monster[index] = new MONSTER_GreenSlime(gamePanel);
        gamePanel.monster[index].worldX = gamePanel.tileSize * 23;
        gamePanel.monster[index].worldY = gamePanel.tileSize * 38;
    }

    public void setInteractiveTile() {

        int index = 0;
        gamePanel.interactiveTile[index] = new INTERACTIVETILE_DryTree(gamePanel, 27, 12);
        index++;

        gamePanel.interactiveTile[index] = new INTERACTIVETILE_DryTree(gamePanel, 28, 12);
        index++;

        gamePanel.interactiveTile[index] = new INTERACTIVETILE_DryTree(gamePanel, 29, 12);
        index++;

        gamePanel.interactiveTile[index] = new INTERACTIVETILE_DryTree(gamePanel, 30, 12);
        index++;

        gamePanel.interactiveTile[index] = new INTERACTIVETILE_DryTree(gamePanel, 31, 12);
        index++;

        gamePanel.interactiveTile[index] = new INTERACTIVETILE_DryTree(gamePanel, 32, 12);
        index++;

        gamePanel.interactiveTile[index] = new INTERACTIVETILE_DryTree(gamePanel, 33, 12);
    }
}
