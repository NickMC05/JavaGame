package object.consumable;

import entity.Entity;
import main.GamePanel;

public class OBJECT_Potion_Red extends Entity {

    GamePanel gamePanel;
    int value = 5;

    public OBJECT_Potion_Red(GamePanel gamePanel) {

        super(gamePanel);

        this.gamePanel = gamePanel;

        type = Type.consumable;
        name = "Red Potion";
        down1 = setup("/objects/potion_red", gamePanel.tileSize, gamePanel.tileSize);
        description = "[" + name + "]\nHeals your life by " + value + ".";
    }

    public void use(Entity entity) {

        gamePanel.gameState = GamePanel.GameState.dialogue;
        gamePanel.ui.currentDialogue = "You drink the " + name + "!\nYour life has been recovered by " + value + ".";

        entity.life += value;

        if (entity.life > entity.maxLife)
            entity.life = entity.maxLife;

        gamePanel.playSoundEffect(2);
    }
}
