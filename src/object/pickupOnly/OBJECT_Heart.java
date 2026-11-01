package object.pickupOnly;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Heart extends Entity {

    GamePanel gamePanel;

    public OBJECT_Heart(GamePanel gamePanel) {

        super(gamePanel);
        this.gamePanel = gamePanel;

        type = Type.pickupOnly;
        name = "Heart";
        value = 2;
        down1 = setup("/objects/heart_full", gamePanel.tileSize, gamePanel.tileSize);

        image = setup("/objects/heart_full", gamePanel.tileSize, gamePanel.tileSize);
        image2 = setup("/objects/heart_half", gamePanel.tileSize, gamePanel.tileSize);
        image3 = setup("/objects/heart_blank", gamePanel.tileSize, gamePanel.tileSize);
    }

    public boolean use(Entity entity) {

        gamePanel.playSoundEffect(2);
        gamePanel.ui.addMessage("Life +" + value);
        entity.life += value;

        return true;
    }
}
