package object.item;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Key extends Entity {

    GamePanel gamePanel;

    public OBJECT_Key(GamePanel gamePanel) {

        super(gamePanel);
        this.gamePanel = gamePanel;

        type = Type.consumable;
        name = "Key";
        down1 = setup("/objects/key", gamePanel.tileSize, gamePanel.tileSize);
        description = "[" + name + "]\nIt opens a door.";
        price = 100;
        stackable = true;
    }

    public boolean use(Entity entity) {

        gamePanel.gameState = GamePanel.GameState.dialogue;

        int objectIndex = getDetected(entity, gamePanel.object, "Door");

        if (objectIndex != 999) {

            gamePanel.ui.currentDialogue = "You use the " + name + " and open the door";
            gamePanel.playSoundEffect(3);
            gamePanel.object[gamePanel.currentMap][objectIndex] = null;

            return true;
        }
        else {

            gamePanel.ui.currentDialogue = "What are you doing?";

            return false;
        }
    }
}
