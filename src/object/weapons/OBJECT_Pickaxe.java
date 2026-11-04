package object.weapons;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Pickaxe extends Entity {

    public static final String objectName = "Pickaxe";

    public OBJECT_Pickaxe(GamePanel gamePanel) {

        super(gamePanel);

        type = Type.pickaxe;
        name = objectName;
        down1 = setup("/objects/pickaxe", gamePanel.tileSize, gamePanel.tileSize);
        attackValue = 3;
        attackArea.width = 30;
        attackArea.height = 30;
        description = "[" + name + "]\nYou will dig it!";
        price = 200;
        knockBackPower = 5;
        motion1_duration = 10;
        motion2_duration = 30;
    }
}
