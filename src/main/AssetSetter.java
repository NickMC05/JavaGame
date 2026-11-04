package main;

import data.Progress;
import entity.NPC_BigRock;
import entity.NPC_Merchant;
import entity.NPC_OldMan;
import monster.MONSTER_Bat;
import monster.MONSTER_GreenSlime;
import monster.MONSTER_Orc;
import monster.MONSTER_SkeletonLord;
import object.consumable.OBJECT_Potion_Red;
import object.consumable.OBJECT_Tent;
import object.item.OBJECT_Key;
import object.light.OBJECT_Lantern;
import object.obstacle.OBJECT_Chest;
import object.obstacle.OBJECT_Door;
import object.obstacle.OBJECT_Door_Iron;
import object.pickupOnly.OBJECT_BlueHeart;
import object.pickupOnly.OBJECT_Coin_Bronze;
import object.pickupOnly.OBJECT_Heart;
import object.pickupOnly.OBJECT_ManaCrystal;
import object.shields.OBJECT_Shield_Blue;
import object.weapons.OBJECT_Axe;
import object.weapons.OBJECT_Pickaxe;
import tile_interactive.INTERACTIVETILE_DestructibleWall;
import tile_interactive.INTERACTIVETILE_DryTree;
import tile_interactive.INTERACTIVETILE_MetalPlate;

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

        mapNumber = 2;
        index = 0;

        gamePanel.object[mapNumber][index] = new OBJECT_Chest(gamePanel);
        gamePanel.object[mapNumber][index].setLoot(new OBJECT_Pickaxe(gamePanel));
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 40;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 41;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_Chest(gamePanel);
        gamePanel.object[mapNumber][index].setLoot(new OBJECT_Potion_Red(gamePanel));
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 13;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 16;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_Chest(gamePanel);
        gamePanel.object[mapNumber][index].setLoot(new OBJECT_Potion_Red(gamePanel));
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 26;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 34;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_Chest(gamePanel);
        gamePanel.object[mapNumber][index].setLoot(new OBJECT_Potion_Red(gamePanel));
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 27;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 15;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_Door_Iron(gamePanel);
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 18;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 23;

        mapNumber = 3;
        index = 0;

        gamePanel.object[mapNumber][index] = new OBJECT_Door_Iron(gamePanel);
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 25;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 15;
        index++;

        gamePanel.object[mapNumber][index] = new OBJECT_BlueHeart(gamePanel);
        gamePanel.object[mapNumber][index].worldX = gamePanel.tileSize * 25;
        gamePanel.object[mapNumber][index].worldY = gamePanel.tileSize * 8;
    }

    public void setNPC() {

        int mapNumber = 0;
        int index = 0;

        gamePanel.npc[mapNumber][index] = new NPC_OldMan(gamePanel);
        gamePanel.npc[mapNumber][index].worldX = gamePanel.tileSize * 21;
        gamePanel.npc[mapNumber][index].worldY = gamePanel.tileSize * 21;

        mapNumber = 1;

        gamePanel.npc[mapNumber][index] = new NPC_Merchant(gamePanel);
        gamePanel.npc[mapNumber][index].worldX = gamePanel.tileSize * 12;
        gamePanel.npc[mapNumber][index].worldY = gamePanel.tileSize * 7;

        mapNumber = 2;

        gamePanel.npc[mapNumber][index] = new NPC_BigRock(gamePanel);
        gamePanel.npc[mapNumber][index].worldX = gamePanel.tileSize * 20;
        gamePanel.npc[mapNumber][index].worldY = gamePanel.tileSize * 25;
        index++;

        gamePanel.npc[mapNumber][index] = new NPC_BigRock(gamePanel);
        gamePanel.npc[mapNumber][index].worldX = gamePanel.tileSize * 11;
        gamePanel.npc[mapNumber][index].worldY = gamePanel.tileSize * 18;
        index++;

        gamePanel.npc[mapNumber][index] = new NPC_BigRock(gamePanel);
        gamePanel.npc[mapNumber][index].worldX = gamePanel.tileSize * 23;
        gamePanel.npc[mapNumber][index].worldY = gamePanel.tileSize * 14;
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

        mapNumber = 2;
        index = 0;

        gamePanel.monster[mapNumber][index] = new MONSTER_Bat(gamePanel);
        gamePanel.monster[mapNumber][index].worldX = gamePanel.tileSize * 34;
        gamePanel.monster[mapNumber][index].worldY = gamePanel.tileSize * 39;
        index++;

        gamePanel.monster[mapNumber][index] = new MONSTER_Bat(gamePanel);
        gamePanel.monster[mapNumber][index].worldX = gamePanel.tileSize * 36;
        gamePanel.monster[mapNumber][index].worldY = gamePanel.tileSize * 25;
        index++;

        gamePanel.monster[mapNumber][index] = new MONSTER_Bat(gamePanel);
        gamePanel.monster[mapNumber][index].worldX = gamePanel.tileSize * 39;
        gamePanel.monster[mapNumber][index].worldY = gamePanel.tileSize * 26;
        index++;

        gamePanel.monster[mapNumber][index] = new MONSTER_Bat(gamePanel);
        gamePanel.monster[mapNumber][index].worldX = gamePanel.tileSize * 28;
        gamePanel.monster[mapNumber][index].worldY = gamePanel.tileSize * 11;
        index++;

        gamePanel.monster[mapNumber][index] = new MONSTER_Bat(gamePanel);
        gamePanel.monster[mapNumber][index].worldX = gamePanel.tileSize * 10;
        gamePanel.monster[mapNumber][index].worldY = gamePanel.tileSize * 19;
        index++;

        gamePanel.monster[mapNumber][index] = new MONSTER_Bat(gamePanel);
        gamePanel.monster[mapNumber][index].worldX = gamePanel.tileSize * 18;
        gamePanel.monster[mapNumber][index].worldY = gamePanel.tileSize * 9;

        mapNumber = 3;
        index = 0;

        if (!Progress.skeletonLordDefeated) {

            gamePanel.monster[mapNumber][index] = new MONSTER_SkeletonLord(gamePanel);
            gamePanel.monster[mapNumber][index].worldX = gamePanel.tileSize * 23;
            gamePanel.monster[mapNumber][index].worldY = gamePanel.tileSize * 16;
        }
    }

    public void setInteractiveTile() {

        int mapNumber = 0;
        int index = 0;

        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DryTree(gamePanel, 27, 12); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DryTree(gamePanel, 28, 12); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DryTree(gamePanel, 29, 12); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DryTree(gamePanel, 30, 12); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DryTree(gamePanel, 31, 12); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DryTree(gamePanel, 32, 12); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DryTree(gamePanel, 33, 12);

        mapNumber = 2;
        index = 0;

        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DestructibleWall(gamePanel, 18, 30); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DestructibleWall(gamePanel, 17, 31); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DestructibleWall(gamePanel, 17, 32); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DestructibleWall(gamePanel, 17, 34); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DestructibleWall(gamePanel, 18, 34); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DestructibleWall(gamePanel, 10, 22); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DestructibleWall(gamePanel, 10, 24); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DestructibleWall(gamePanel, 38, 18); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DestructibleWall(gamePanel, 38, 19); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DestructibleWall(gamePanel, 38, 20); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DestructibleWall(gamePanel, 38, 21); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DestructibleWall(gamePanel, 18, 13); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DestructibleWall(gamePanel, 18, 14); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DestructibleWall(gamePanel, 22, 28); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DestructibleWall(gamePanel, 30, 28); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_DestructibleWall(gamePanel, 32, 28); index++;

        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_MetalPlate(gamePanel, 20, 22); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_MetalPlate(gamePanel, 8 , 17); index++;
        gamePanel.interactiveTile[mapNumber][index] = new INTERACTIVETILE_MetalPlate(gamePanel, 39, 31);
    }
}
