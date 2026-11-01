package object.item;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Key extends Entity {

    public OBJECT_Key(GamePanel gamePanel) {

        super(gamePanel);

        name = "Key";
        down1 = setup("/objects/key", gamePanel.tileSize, gamePanel.tileSize);
        description = "[" + name + "]\nIt opens a door.";
        price = 100;
    }
}
