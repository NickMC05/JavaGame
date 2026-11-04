package object.pickupOnly;

import entity.Entity;
import main.CutsceneManager;
import main.GamePanel;

public class OBJECT_BlueHeart extends Entity {

    GamePanel gamePanel;
    public static final String objectName = "Blue Heart";

    public OBJECT_BlueHeart(GamePanel gamePanel) {

        super(gamePanel);
        this.gamePanel = gamePanel;

        type = Type.pickupOnly;
        name = objectName;
        down1 = setup("/objects/blueheart", gamePanel.tileSize, gamePanel.tileSize);

        setDialogues();
    }

    public void setDialogues() {

        dialogues[0][0] = "You pick up a beautiful blue gem.";
        dialogues[0][1] = "You find the " + name + ", the legendary treasure!";
    }

    public boolean use(Entity entity) {

        gamePanel.gameState = GamePanel.GameState.cutscene;
        gamePanel.cutsceneManager.currentScene = CutsceneManager.Scene.ending;

        return true;
    }
}
