package data;

import entity.Entity;
import main.GamePanel;
import object.archieved.OBJECT_Boots;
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
import object.shields.OBJECT_Shield_Wood;
import object.weapons.OBJECT_Axe;
import object.weapons.OBJECT_Sword_Normal;

import java.io.*;

public class SaveLoad {

    GamePanel gamePanel;

    public SaveLoad(GamePanel gamePanel) {
        
        this.gamePanel = gamePanel;
    }

    public Entity getObject(String itemName) {

        Entity object = null;

        switch (itemName) {

            case "Woodcutter's Axe" -> object = new OBJECT_Axe(gamePanel);
            case "Boots"            -> object = new OBJECT_Boots(gamePanel);
            case "Normal Sword"     -> object = new OBJECT_Sword_Normal(gamePanel);
            case "Key"              -> object = new OBJECT_Key(gamePanel);
            case "Lantern"          -> object = new OBJECT_Lantern(gamePanel);
            case "Red Potion"       -> object = new OBJECT_Potion_Red(gamePanel);
            case "Blue Shield"      -> object = new OBJECT_Shield_Blue(gamePanel);
            case "Wood Shield"      -> object = new OBJECT_Shield_Wood(gamePanel);
            case "Tent"             -> object = new OBJECT_Tent(gamePanel);
            case "Door"             -> object = new OBJECT_Door(gamePanel);
            case "Chest"            -> object = new OBJECT_Chest(gamePanel);
            case "Bronze Coin"      -> object = new OBJECT_Coin_Bronze(gamePanel);
            case "Heart"            -> object = new OBJECT_Heart(gamePanel);
            case "Mana Crystal"     -> object = new OBJECT_ManaCrystal(gamePanel);

            default                 -> System.out.println("Object not found: " + itemName);
        }

        return object;
    }

    public void save() {

        try {

            ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(new File("save.dat")));
            DataStorage dataStorage = new DataStorage();

            // Player stats
            dataStorage.level = gamePanel.player.level;
            dataStorage.maxLife = gamePanel.player.maxLife;
            dataStorage.life = gamePanel.player.life;
            dataStorage.maxMana = gamePanel.player.maxMana;
            dataStorage.mana = gamePanel.player.mana;
            dataStorage.strength = gamePanel.player.strength;
            dataStorage.dexterity = gamePanel.player.dexterity;
            dataStorage.exp = gamePanel.player.exp;
            dataStorage.nextLevelExp = gamePanel.player.nextLevelExp;
            dataStorage.coin = gamePanel.player.coin;

            // Player inventory
            for (int i = 0; i < gamePanel.player.inventory.size(); i++) {
                dataStorage.itemNames.add(gamePanel.player.inventory.get(i).name);
                dataStorage.itemAmounts.add(gamePanel.player.inventory.get(i).amount);
            }

            // Player equipment
            dataStorage.currentWeaponSlot = gamePanel.player.getCurrentWeaponSlot();
            dataStorage.currentShieldSlot = gamePanel.player.getCurrentShieldSlot();

            // Objects on map
            dataStorage.mapObjectNames = new String[gamePanel.maxMap][gamePanel.object[1].length];
            dataStorage.mapObjectWorldX = new int[gamePanel.maxMap][gamePanel.object[1].length];
            dataStorage.mapObjectWorldY = new int[gamePanel.maxMap][gamePanel.object[1].length];
            dataStorage.mapObjectLootNames = new String[gamePanel.maxMap][gamePanel.object[1].length];
            dataStorage.mapObjectOpened = new boolean[gamePanel.maxMap][gamePanel.object[1].length];

            for (int mapNumber = 0; mapNumber < gamePanel.maxMap; mapNumber++) {

                for (int i = 0; i < gamePanel.object[1].length; i++) {

                    if (gamePanel.object[mapNumber][i] == null) {

                        dataStorage.mapObjectNames[mapNumber][i] = "NA";
                    }
                    else {

                        dataStorage.mapObjectNames[mapNumber][i] = gamePanel.object[mapNumber][i].name;
                        dataStorage.mapObjectWorldX[mapNumber][i] = gamePanel.object[mapNumber][i].worldX;
                        dataStorage.mapObjectWorldY[mapNumber][i] = gamePanel.object[mapNumber][i].worldY;

                        if (gamePanel.object[mapNumber][i].loot != null)
                            dataStorage.mapObjectLootNames[mapNumber][i] = gamePanel.object[mapNumber][i].loot.name;

                        dataStorage.mapObjectOpened[mapNumber][i] = gamePanel.object[mapNumber][i].opened;
                    }
                }
            }

            // Write the DataStorage object
            objectOutputStream.writeObject(dataStorage);
        }
        catch (Exception e) {
            System.out.println("Save Exception!");
            System.out.println(e);
        }
    }

    public void load() {

        try {

            ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(new File("save.dat")));
            DataStorage dataStorage = (DataStorage)objectInputStream.readObject();

            gamePanel.player.level = dataStorage.level;
            gamePanel.player.maxLife = dataStorage.maxLife;
            gamePanel.player.life = dataStorage.life;
            gamePanel.player.maxMana = dataStorage.maxMana;
            gamePanel.player.mana = dataStorage.mana;
            gamePanel.player.strength = dataStorage.strength;
            gamePanel.player.dexterity = dataStorage.dexterity;
            gamePanel.player.exp = dataStorage.exp;
            gamePanel.player.nextLevelExp = dataStorage.nextLevelExp;
            gamePanel.player.coin = dataStorage.coin;

            // Player inventory
            gamePanel.player.inventory.clear();
            for (int i = 0; i < dataStorage.itemNames.size(); i++) {
                gamePanel.player.inventory.add(getObject(dataStorage.itemNames.get(i)));
                gamePanel.player.inventory.get(i).amount = dataStorage.itemAmounts.get(i);
            }

            // Player equipment
            gamePanel.player.currentWeapon = gamePanel.player.inventory.get(dataStorage.currentWeaponSlot);
            gamePanel.player.currentShield = gamePanel.player.inventory.get(dataStorage.currentShieldSlot);
            gamePanel.player.getAttack();
            gamePanel.player.getDefense();
            gamePanel.player.getAttackImage();

            // Objects on map
            for (int mapNumber = 0; mapNumber < gamePanel.maxMap; mapNumber++) {

                for (int i = 0; i < gamePanel.object[1].length; i++) {

                    if (dataStorage.mapObjectNames[mapNumber][i].equals("NA")) {

                        gamePanel.object[mapNumber][i] = null;
                    }
                    else {

                        gamePanel.object[mapNumber][i] = getObject(dataStorage.mapObjectNames[mapNumber][i]);
                        gamePanel.object[mapNumber][i].worldX = dataStorage.mapObjectWorldX[mapNumber][i];
                        gamePanel.object[mapNumber][i].worldY = dataStorage.mapObjectWorldY[mapNumber][i];

                        if (dataStorage.mapObjectLootNames[mapNumber][i] != null)
                            gamePanel.object[mapNumber][i].loot = getObject(dataStorage.mapObjectNames[mapNumber][i]);

                        gamePanel.object[mapNumber][i].opened = dataStorage.mapObjectOpened[mapNumber][i];

                        if (gamePanel.object[mapNumber][i].opened)
                            gamePanel.object[mapNumber][i].down1 = gamePanel.object[mapNumber][i].image2;
                    }
                }
            }
        }
        catch (Exception e) {
            System.out.println("Load Exception!");
            System.out.println(e);
        }
    }
}
