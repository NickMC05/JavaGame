package object.archieved;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Boots extends Entity {

    public static final String objectName = "Boots";

    public OBJECT_Boots(GamePanel gamePanel) {

        super(gamePanel);

        name = objectName;
        down1 = setup("/objects/boots", gamePanel.tileSize, gamePanel.tileSize);
    }
}
