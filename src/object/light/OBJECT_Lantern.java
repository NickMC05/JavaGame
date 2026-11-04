package object.light;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Lantern extends Entity {

    public static final String objectName = "Lantern";

    public OBJECT_Lantern(GamePanel gamePanel) {

        super(gamePanel);

        type = Type.light;
        name = objectName;
        down1 = setup("/objects/lantern", gamePanel.tileSize, gamePanel.tileSize);
        description = "[" + name + "]\nIlluminates your\nsurroundings.";
        price = 200;
        lightRadius = 360;
    }
}
