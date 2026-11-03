package object.shields;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Shield_Blue extends Entity {

    public static final String objectName = "Blue Shield";

    public OBJECT_Shield_Blue(GamePanel gamePanel) {

        super(gamePanel);

        type = Type.shield;
        name = objectName;
        down1 = setup("/objects/shield_blue", gamePanel.tileSize, gamePanel.tileSize);
        defenseValue = 2;
        description = "[" + name + "]\nA shiny blue shield.";
        price = 250;
    }
}
