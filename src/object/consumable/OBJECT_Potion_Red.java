package object.consumable;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Potion_Red extends Entity {

    public static final String objectName = "Red Potion";

    GamePanel gamePanel;

    public OBJECT_Potion_Red(GamePanel gamePanel) {

        super(gamePanel);

        this.gamePanel = gamePanel;

        type = Type.consumable;
        name = objectName;
        value = 5;
        down1 = setup("/objects/potion_red", gamePanel.tileSize, gamePanel.tileSize);
        description = "[" + name + "]\nHeals your life by " + value + ".";
        price = 25;
        stackable = true;
    }

    public void setDialogue() {

        dialogues[0][0] = "You drink the " + name + "!\nYour life has been recovered by " + value + ".";
    }

    public boolean use(Entity entity) {

        startDialogue(this, 0);

        entity.life += value;

        gamePanel.playSoundEffect(2);

        return true;
    }
}
