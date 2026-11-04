package entity;

import main.GamePanel;
import object.archieved.OBJECT_Boots;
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
import object.shields.OBJECT_Shield_Wood;
import object.weapons.OBJECT_Axe;
import object.weapons.OBJECT_Pickaxe;
import object.weapons.OBJECT_Sword_Normal;

public class EntityGenerator {

    GamePanel gamePanel;

    public EntityGenerator(GamePanel gamePanel) {
        this.gamePanel = gamePanel;
    }

    public Entity getObject(String itemName) {

        Entity object = null;

        switch (itemName) {

            case OBJECT_Axe.objectName          -> object = new OBJECT_Axe(gamePanel);
            case OBJECT_Boots.objectName        -> object = new OBJECT_Boots(gamePanel);
            case OBJECT_Sword_Normal.objectName -> object = new OBJECT_Sword_Normal(gamePanel);
            case OBJECT_Key.objectName          -> object = new OBJECT_Key(gamePanel);
            case OBJECT_Lantern.objectName      -> object = new OBJECT_Lantern(gamePanel);
            case OBJECT_Potion_Red.objectName   -> object = new OBJECT_Potion_Red(gamePanel);
            case OBJECT_Shield_Blue.objectName  -> object = new OBJECT_Shield_Blue(gamePanel);
            case OBJECT_Shield_Wood.objectName  -> object = new OBJECT_Shield_Wood(gamePanel);
            case OBJECT_Tent.objectName         -> object = new OBJECT_Tent(gamePanel);
            case OBJECT_Door.objectName         -> object = new OBJECT_Door(gamePanel);
            case OBJECT_Door_Iron.objectName    -> object = new OBJECT_Door_Iron(gamePanel);
            case OBJECT_Chest.objectName        -> object = new OBJECT_Chest(gamePanel);
            case OBJECT_Coin_Bronze.objectName  -> object = new OBJECT_Coin_Bronze(gamePanel);
            case OBJECT_Heart.objectName        -> object = new OBJECT_Heart(gamePanel);
            case OBJECT_ManaCrystal.objectName  -> object = new OBJECT_ManaCrystal(gamePanel);
            case OBJECT_Pickaxe.objectName      -> object = new OBJECT_Pickaxe(gamePanel);
            case OBJECT_BlueHeart.objectName    -> object = new OBJECT_BlueHeart(gamePanel);

            default                             -> System.out.println("Object not found: " + itemName);
        }

        return object;
    }
}
