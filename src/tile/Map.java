package tile;


import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import main.GamePanel;

public class Map extends TileManager {

    GamePanel gamePanel;
    BufferedImage worldMap[];
    public boolean miniMapOn = false;

    public Map(GamePanel gamePanel) {

        super(gamePanel);
        this.gamePanel = gamePanel;
        createWorldMap();
    }

    public void createWorldMap() {

        worldMap = new BufferedImage[gamePanel.maxMap];
        int worldMapWidth = gamePanel.tileSize * gamePanel.maxWorldColumns;
        int worldMapHeight = gamePanel.tileSize * gamePanel.maxWorldRows;

        for (int i = 0; i < gamePanel.maxMap; i++) {

            worldMap[i] = new BufferedImage(worldMapWidth, worldMapHeight, BufferedImage.TYPE_INT_ARGB);
            Graphics2D graphics2D = (Graphics2D) worldMap[i].createGraphics();

            int column = 0;
            int row = 0;

            while (column < gamePanel.maxWorldColumns && row < gamePanel.maxWorldRows) {

                int tileNum = mapTileNumber[i][column][row];
                int x = gamePanel.tileSize * column;
                int y = gamePanel.tileSize * row;
                graphics2D.drawImage(tile[tileNum].image, x, y, null);

                column++;
                if (column == gamePanel.maxWorldColumns) {
                    column = 0;
                    row++;
                }
            }

            graphics2D.dispose();
        }
    }

    public void drawFullMapScreen(Graphics2D graphics2D) {

        // Background Color
        graphics2D.setColor(Color.black);
        graphics2D.fillRect(0, 0, gamePanel.screenWidth, gamePanel.screenHeight);

        // Draw Map
        int width = 500;
        int height = 500;
        int x = (gamePanel.screenWidth / 2) - (width / 2);
        int y = (gamePanel.screenHeight / 2) - (height / 2);
        graphics2D.drawImage(worldMap[gamePanel.currentMap], x, y, width, height, null);

        // Draw Player
        double scale = (double) (gamePanel.tileSize * gamePanel.maxWorldColumns) / width;
        int playerX = (int) (x + gamePanel.player.worldX / scale);
        int playerY = (int) (y + gamePanel.player.worldY / scale);
        int playerSize = (int) (gamePanel.tileSize / scale);
        graphics2D.drawImage(gamePanel.player.down1, playerX, playerY, playerSize, playerSize, null);

        // Hint
        graphics2D.setFont(graphics2D.getFont().deriveFont(32F));
        graphics2D.setColor(Color.white);
        graphics2D.drawString("Press M to close", 800, 550);
    }

    public void drawMiniMap(Graphics2D graphics2D) {

        if (miniMapOn) {

            // Draw Map
            int width = 200;
            int height = 200;
            int x = gamePanel.screenWidth - width - 50;
            int y = 50;

            graphics2D.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.8F));
            graphics2D.drawImage(worldMap[gamePanel.currentMap], x, y, width, height, null);

            // Draw Player
            double scale = (double) (gamePanel.tileSize * gamePanel.maxWorldColumns) / width;
            int playerX = (int) (x + gamePanel.player.worldX / scale);
            int playerY = (int) (y + gamePanel.player.worldY / scale);
            int playerSize = (int) (gamePanel.tileSize / 3);
            graphics2D.drawImage(gamePanel.player.down1, playerX-6, playerY-6, playerSize, playerSize, null);

            graphics2D.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1F));
        }
    }
}
