package tile_interactive;

import entity.Entity;
import main.GamePanel;

public class INTERACTIVETILE_DryTree extends InteractiveTile {

    GamePanel gamePanel;

    public INTERACTIVETILE_DryTree(GamePanel gamePanel, int column, int row) {

        super(gamePanel, column, row);
        this.gamePanel = gamePanel;

        this.worldX = gamePanel.tileSize * column;
        this.worldY = gamePanel.tileSize * row;

        down1 = setup("/tiles_interactive/drytree", gamePanel.tileSize, gamePanel.tileSize);
        destructible = true;
        life = 3;
    }

    public boolean isCorrectItem(Entity entity) {

        boolean isCorrectItem = false;

        if (entity.currentWeapon.type == Type.axe)
            isCorrectItem = true;

        return isCorrectItem;
    }

    public void playSoundEffect() {

        gamePanel.playSoundEffect(11);
    }

    public InteractiveTile getDestroyedForm() {

        return new INTERACTIVETILE_Trunk(gamePanel, worldX/gamePanel.tileSize, worldY/gamePanel.tileSize);
    }
}
