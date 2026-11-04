package object.obstacle;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Door_Iron extends Entity {

    public static final String objectName = "Iron Door";

    GamePanel gamePanel;

    public OBJECT_Door_Iron(GamePanel gamePanel) {

        super(gamePanel);
        this.gamePanel = gamePanel;

        type = Type.obstacle;
        name = objectName;
        down1 = setup("/objects/door_iron", gamePanel.tileSize, gamePanel.tileSize);
        collision = true;

        solidArea.x = 0;
        solidArea.y = 16;
        solidArea.width = 48;
        solidArea.height = 32;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;

        setDialogue();
    }

    public void setDialogue() {

        dialogues[0][0] = "It won't budge.";
    }

    @Override
    public void interact() {

        startDialogue(this, 0);
    }
}
