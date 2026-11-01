package object.shields;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Shield_Wood extends Entity {

    public OBJECT_Shield_Wood(GamePanel gamePanel) {

        super(gamePanel);

        type = Type.shield;
        name = "Wood Shield";
        down1 = setup("/objects/shield_wood", gamePanel.tileSize, gamePanel.tileSize);
        defenseValue = 1;
        description = "[" + name + "]\nMade by wood.";
        price = 35;
    }
}
