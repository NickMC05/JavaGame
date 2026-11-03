package object.pickupOnly;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Coin_Bronze extends Entity {

    public static final String objectName = "Bronze Coin";

    GamePanel gamePanel;
    public OBJECT_Coin_Bronze(GamePanel gamePanel) {

        super(gamePanel);
        this.gamePanel = gamePanel;

        type = Type.pickupOnly;
        name = objectName;
        value = 1;
        down1 = setup("/objects/coin_bronze", gamePanel.tileSize, gamePanel.tileSize);
    }

    public boolean use(Entity entity) {

        gamePanel.playSoundEffect(1);
        gamePanel.ui.addMessage("Coin +" + value);
        gamePanel.player.coin += value;

        return true;
    }
}
