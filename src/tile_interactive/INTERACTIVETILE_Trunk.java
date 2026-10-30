package tile_interactive;

import entity.Entity;
import main.GamePanel;

public class INTERACTIVETILE_Trunk extends InteractiveTile {

    GamePanel gamePanel;

    public INTERACTIVETILE_Trunk(GamePanel gamePanel, int column, int row) {

        super(gamePanel, column, row);
        this.gamePanel = gamePanel;

        this.worldX = gamePanel.tileSize * column;
        this.worldY = gamePanel.tileSize * row;

        down1 = setup("/tiles_interactive/trunk", gamePanel.tileSize, gamePanel.tileSize);
        destructible = true;

        solidArea.x = 0;
        solidArea.y = 0;
        solidArea.width = 0;
        solidArea.height = 0;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
    }
}
