package object;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Sword_Normal extends Entity {

    public OBJECT_Sword_Normal(GamePanel gamePanel) {

        super(gamePanel);

        name = "Normal Sword";
        down1 = setup("/objects/sword_normal", gamePanel.tileSize, gamePanel.tileSize);
        attackValue = 3;
        description = "[" + name + "]\nAn old sword.";
    }
}
