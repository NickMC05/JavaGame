package entity;

import main.GamePanel;
import object.consumable.OBJECT_Potion_Red;
import object.item.OBJECT_Key;
import object.shields.OBJECT_Shield_Blue;
import object.shields.OBJECT_Shield_Wood;
import object.weapons.OBJECT_Axe;
import object.weapons.OBJECT_Sword_Normal;

public class NPC_Merchant extends Entity {

    public NPC_Merchant(GamePanel gamePanel) {

        super(gamePanel);

        speed = 1;
        direction = "down";

        solidArea.x = 11;
        solidArea.y = 21;
        solidArea.width = 26;
        solidArea.height = 21;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        getImage();
        setDialogue();
        setItems();
    }

    public void getImage() {

        up1 = setup("/npc/merchant_down_1", gamePanel.tileSize, gamePanel.tileSize);
        up2 = setup("/npc/merchant_down_2", gamePanel.tileSize, gamePanel.tileSize);
        down1 = setup("/npc/merchant_down_1", gamePanel.tileSize, gamePanel.tileSize);
        down2 = setup("/npc/merchant_down_2", gamePanel.tileSize, gamePanel.tileSize);
        left1 = setup("/npc/merchant_down_1", gamePanel.tileSize, gamePanel.tileSize);
        left2 = setup("/npc/merchant_down_2", gamePanel.tileSize, gamePanel.tileSize);
        right1 = setup("/npc/merchant_down_1", gamePanel.tileSize, gamePanel.tileSize);
        right2 = setup("/npc/merchant_down_2", gamePanel.tileSize, gamePanel.tileSize);
    }

    public void setDialogue() {

        dialogues[0] = "Oh hi. Trade?";
    }

    public void setItems() {

        inventory.add(new OBJECT_Potion_Red(gamePanel));
        inventory.add(new OBJECT_Key(gamePanel));
        inventory.add(new OBJECT_Sword_Normal(gamePanel));
        inventory.add(new OBJECT_Axe(gamePanel));
        inventory.add(new OBJECT_Shield_Wood(gamePanel));
        inventory.add(new OBJECT_Shield_Blue(gamePanel));
    }

    public void speak() {

        super.speak();
        gamePanel.gameState = GamePanel.GameState.trade;
        gamePanel.ui.npc = this;
    }
}
