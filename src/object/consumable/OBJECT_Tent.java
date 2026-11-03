package object.consumable;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Tent extends Entity {

    public static final String objectName = "Tent";

    GamePanel gamePanel;

    public OBJECT_Tent(GamePanel gamePanel) {
        super(gamePanel);
        this.gamePanel = gamePanel;

        type = Type.consumable;
        name = objectName;
        down1 = setup("/objects/tent", gamePanel.tileSize, gamePanel.tileSize);
        description = "[" + name + "]\nYou can sleep until\nnext morning.";
        price = 300;
        stackable = true;
    }

    public boolean use(Entity entity) {

        gamePanel.gameState = GamePanel.GameState.sleep;
        gamePanel.playSoundEffect(14);
        gamePanel.player.life = gamePanel.player.maxLife;
        gamePanel.player.mana = gamePanel.player.maxMana;
        gamePanel.player.getSleepingImage(down1);
        return true;
    }
}
