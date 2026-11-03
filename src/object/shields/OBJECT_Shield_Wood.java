package object.shields;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Shield_Wood extends Entity {

    public static final String objectName = "Wood Shield";

    public OBJECT_Shield_Wood(GamePanel gamePanel) {

        super(gamePanel);

        type = Type.shield;
        name = objectName;
        down1 = setup("/objects/shield_wood", gamePanel.tileSize, gamePanel.tileSize);
        defenseValue = 1;
        description = "[" + name + "]\nMade by wood.";
        price = 35;
    }
}
