package object;

import entity.Entity;
import main.GamePanel;

public class OBJECT_ManaCrystal extends Entity {

    GamePanel gamePanel;

    public OBJECT_ManaCrystal(GamePanel gamePanel) {

        super(gamePanel);
        this.gamePanel = gamePanel;

        name = "Mana Crystal";
        image = setup("/objects/manacrystal_full", gamePanel.tileSize, gamePanel.tileSize);
        image2 = setup("/objects/manacrystal_blank", gamePanel.tileSize, gamePanel.tileSize);
    }
}
