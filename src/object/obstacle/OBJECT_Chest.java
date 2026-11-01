package object.obstacle;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Chest extends Entity {

    GamePanel gamePanel;
    Entity loot;
    boolean opened = false;

    public OBJECT_Chest(GamePanel gamePanel, Entity loot) {

        super(gamePanel);
        this.gamePanel = gamePanel;
        this.loot = loot;

        type = Type.obstacle;
        name = "Chest";
        image = setup("/objects/chest", gamePanel.tileSize, gamePanel.tileSize);
        image2 = setup("/objects/chest_opened", gamePanel.tileSize, gamePanel.tileSize);
        down1 = image;
        collision = true;

        solidArea.x = 4;
        solidArea.y = 16;
        solidArea.width = 40;
        solidArea.height = 32;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
    }

    public void interact() {

        gamePanel.gameState = GamePanel.GameState.dialogue;

        if (!opened) {

            gamePanel.playSoundEffect(3);

            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("You open the chest and find a " + loot.name + "!");

            if (gamePanel.player.inventory.size() == gamePanel.player.maxInventorySize) {

                stringBuilder.append("\n...But you can't carry anymore!");
            }
            else {

                stringBuilder.append("\n You obtain the " + loot.name + "!");
                gamePanel.player.inventory.add(loot);
                down1 = image2;
                opened = true;
            }

            gamePanel.ui.currentDialogue = stringBuilder.toString();
        }
        else {

            gamePanel.ui.currentDialogue = "It's empty...";
        }
    }
}
