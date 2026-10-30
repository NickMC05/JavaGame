package object.archieved;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Chest extends Entity {

    public OBJECT_Chest(GamePanel gamePanel) {

        super(gamePanel);

        name = "Chest";
        down1 = setup("/objects/chest", gamePanel.tileSize, gamePanel.tileSize);
    }
}
