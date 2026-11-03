package main;

import entity.NPC_Merchant;
import entity.NPC_OldMan;
import monster.MONSTER_GreenSlime;
import monster.MONSTER_Orc;
import object.consumable.OBJECT_Potion_Red;
import object.consumable.OBJECT_Tent;
import object.item.OBJECT_Key;
import object.light.OBJECT_Lantern;
import object.obstacle.OBJECT_Chest;
import object.obstacle.OBJECT_Door;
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

        int mapNumber = 0;
        int index = 0;

        gamePanel.object[mapNumber][index] = new OBJECT_Tent(gamePanel);
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 15;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 20;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_Lantern(gamePanel);
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 18;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 20;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_Coin_Bronze(gamePanel);
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 25;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 23;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_Coin_Bronze(gamePanel);
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 21;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 19;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_Coin_Bronze(gamePanel);
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 26;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 21;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_Axe(gamePanel);
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 33;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 21;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_Shield_Blue(gamePanel);
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 35;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 21;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_Potion_Red(gamePanel);
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 21;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 20;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_Potion_Red(gamePanel);
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 20;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 20;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_Potion_Red(gamePanel);
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 19;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 20;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_Heart(gamePanel);
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 22;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 29;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_ManaCrystal(gamePanel);
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 22;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 31;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_Door(gamePanel);
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 14;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 28;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_Door(gamePanel);
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 12;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 12;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_Chest(gamePanel);
        gamePanel.object[mapNumber][index].setLoot(new OBJECT_Key(gamePanel));
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 30;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 29;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_Chest(gamePanel);
        gamePanel.object[mapNumber][index].setLoot(new OBJECT_Tent(gamePanel));
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 17;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 20;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_Chest(gamePanel);
        gamePanel.object[mapNumber][index].setLoot(new OBJECT_Potion_Red(gamePanel));
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 16;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 20;
    }

    public void setNPC() {

        int mapNumber = 0;

        gamePanel.npc[mapNumber][0] = new NPC_OldMan(gamePanel);
        gamePanel.npc[mapNumber][0].worldX = gamePanel.tileSize * 21;
        gamePanel.npc[mapNumber][0].worldY = gamePanel.tileSize * 21;

        mapNumber = 1;
        gamePanel.npc[mapNumber][0] = new NPC_Merchant(gamePanel);
        gamePanel.npc[mapNumber][0].worldX = gamePanel.tileSize * 12;
        gamePanel.npc[mapNumber][0].worldY = gamePanel.tileSize * 7;
    }

    public void setMonster() {

        int mapNumber = 0;
        int index = 0;

        gamePanel.monster[mapNumber][index] = new MONSTER_GreenSlime(gamePanel);
        gamePanel.monster[mapNumber][index].worldX = gamePanel.tileSize * 23;
        gamePanel.monster[mapNumber][index].worldY = gamePanel.tileSize * 36;
        index++;

        gamePanel.monster[mapNumber][index] = new MONSTER_GreenSlime(gamePanel);
        gamePanel.monster[mapNumber][index].worldX = gamePanel.tileSize * 23;
        gamePanel.monster[mapNumber][index].worldY = gamePanel.tileSize * 37;
        index++;

        gamePanel.monster[mapNumber][index] = new MONSTER_GreenSlime(gamePanel);
        gamePanel.monster[mapNumber][index].worldX = gamePanel.tileSize * 23;
        gamePanel.monster[mapNumber][index].worldY = gamePanel.tileSize * 38;
        index++;

        gamePanel.monster[mapNumber][index] = new MONSTER_Orc(gamePanel);
        gamePanel.monster[mapNumber][index].worldX = gamePanel.tileSize * 12;
        gamePanel.monster[mapNumber][index].worldY = gamePanel.tileSize * 33;
    }

    public void setInteractiveTile() {

        int mapNumber = 0;
        int index = 0;

        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DryTree(gamePanel, 27, 12);
        index++;

        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DryTree(gamePanel, 28, 12);
        index++;

        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DryTree(gamePanel, 29, 12);
        index++;

        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DryTree(gamePanel, 30, 12);
        index++;

        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DryTree(gamePanel, 31, 12);
        index++;

        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DryTree(gamePanel, 32, 12);
        index++;

        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DryTree(gamePanel, 33, 12);
    }
}
