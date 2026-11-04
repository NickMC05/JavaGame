package tile_interactive;

import main.GamePanel;

public class INTERACTIVETILE_MetalPlate extends InteractiveTile {

    GamePanel gamePanel;
    public static final String interactiveTileName = "Matal Plate";

    public INTERACTIVETILE_MetalPlate(GamePanel gamePanel, int column, int row) {

        super(gamePanel, column, row);
        this.gamePanel = gamePanel;

        this.worldX = gamePanel.tileSize * column;
        this.worldY = gamePanel.tileSize * row;

        name = interactiveTileName;
        down1 = setup("/tiles_interactive/metalplate", gamePanel.tileSize, gamePanel.tileSize);
        destructible = true;

        solidArea.x = 0;
        solidArea.y = 0;
        solidArea.width = 0;
        solidArea.height = 0;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
    }
}
