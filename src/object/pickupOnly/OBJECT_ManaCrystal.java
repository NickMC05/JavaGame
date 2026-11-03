package object.pickupOnly;

import entity.Entity;
import main.GamePanel;

public class OBJECT_ManaCrystal extends Entity {

    public static final String objectName = "Mana Crystal";

    GamePanel gamePanel;

    public OBJECT_ManaCrystal(GamePanel gamePanel) {

        super(gamePanel);
        this.gamePanel = gamePanel;

        type = Type.pickupOnly;
        name = objectName;
        value = 1;
        down1 = setup("/objects/manacrystal_full", gamePanel.tileSize, gamePanel.tileSize);
        image = setup("/objects/manacrystal_full", gamePanel.tileSize, gamePanel.tileSize);
        image2 = setup("/objects/manacrystal_blank", gamePanel.tileSize, gamePanel.tileSize);
    }

    public boolean use(Entity entity) {

        gamePanel.playSoundEffect(2);
        gamePanel.ui.addMessage("Mana +" + value);
        entity.mana += value;

        return true;
    }
}
