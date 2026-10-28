package object;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Heart extends Entity {

    public OBJECT_Heart(GamePanel gamePanel) {

        super(gamePanel);

        name = "Heart";
        image = setup("/objects/heart_full");
        image2 = setup("/objects/heart_half");
        image3 = setup("/objects/heart_blank");
    }
}
