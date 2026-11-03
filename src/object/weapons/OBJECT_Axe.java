package object.weapons;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Axe extends Entity {

    public static final String objectName = "Woodcutter's Axe";

    public OBJECT_Axe(GamePanel gamePanel) {

        super(gamePanel);

        type = Type.axe;
        name = objectName;
        down1 = setup("/objects/axe", gamePanel.tileSize, gamePanel.tileSize);
        attackValue = 2;
        attackArea.width = 30;
        attackArea.height = 30;
        description = "[" + name + "]\nA bit rusty but still\ncan cut some trees.";
        price = 75;
        knockBackPower = 10;
        motion1_duration = 20;
        motion2_duration = 40;
    }
}
