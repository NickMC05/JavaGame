package object.item;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Key extends Entity {

    public static final String objectName = "Key";

    GamePanel gamePanel;

    public OBJECT_Key(GamePanel gamePanel) {

        super(gamePanel);
        this.gamePanel = gamePanel;

        type = Type.consumable;
        name = objectName;
        down1 = setup("/objects/key", gamePanel.tileSize, gamePanel.tileSize);
        description = "[" + name + "]\nIt opens a door.";
        price = 100;
        stackable = true;
    }

    public void setDialogue() {

        dialogues[0][0] = "You use the " + name + " and open the door";

        dialogues[1][0] = "What are you doing?";
    }

    public boolean use(Entity entity) {

        int objectIndex = getDetected(entity, gamePanel.object, "Door");

        if (objectIndex != 999) {

            startDialogue(this, 0);
            gamePanel.playSoundEffect(3);
            gamePanel.object[gamePanel.currentMap][objectIndex] = null;

            return true;
        }
        else {

            startDialogue(this, 1);

            return false;
        }
    }
}
