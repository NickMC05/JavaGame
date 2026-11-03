package object.weapons;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Sword_Normal extends Entity {

    public static final String objectName = "Normal Sword";

    public OBJECT_Sword_Normal(GamePanel gamePanel) {

        super(gamePanel);

        type = Type.sword;
        name = objectName;
        down1 = setup("/objects/sword_normal", gamePanel.tileSize, gamePanel.tileSize);
        attackValue = 3;
        attackArea.width = 36;
        attackArea.height = 36;
        description = "[" + name + "]\nAn old sword.";
        price = 20;
        knockBackPower = 2;
        motion1_duration = 5;
        motion2_duration = 25;
    }
}
