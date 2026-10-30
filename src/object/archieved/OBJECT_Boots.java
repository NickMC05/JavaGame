package object.archieved;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Boots extends Entity {

    public OBJECT_Boots(GamePanel gamePanel) {

        super(gamePanel);

        name = "Boots";
        down1 = setup("/objects/boots", gamePanel.tileSize, gamePanel.tileSize);
    }
}
