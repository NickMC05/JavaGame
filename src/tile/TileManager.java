package tile;

import main.GamePanel;
import main.UtilityTool;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class TileManager {

    GamePanel gamePanel;
    public Tile[] tile;
    public int mapTileNumber[][][];

    public TileManager(GamePanel gamePanel) {

        this.gamePanel = gamePanel;

        // TODO: remove magic number (number of types for tile)
        tile = new Tile[50];
        mapTileNumber = new int[gamePanel.maxMap][gamePanel.maxWorldColumns][gamePanel.maxWorldRows];

        getTileImage();
        loadMap("/maps/worldV3.txt", 0);
        loadMap("/maps/interiorV1.txt", 1);
    }

    private void getTileImage() {

        // Placeholder
        setup(0, "grass00", false);
        setup(1, "grass00", false);
        setup(2, "grass00", false);
        setup(3, "grass00", false);
        setup(4, "grass00", false);
        setup(5, "grass00", false);
        setup(6, "grass00", false);
        setup(7, "grass00", false);
        setup(8, "grass00", false);
        setup(9, "grass00", false);

        // In-use tiles
        setup(10, "grass00", false);
        setup(11, "grass01", false);
        setup(12, "water00", true);
        setup(13, "water01", true);
        setup(14, "water02", true);
        setup(15, "water03", true);
        setup(16, "water04", true);
        setup(17, "water05", true);
        setup(18, "water06", true);
        setup(19, "water07", true);
        setup(20, "water08", true);
        setup(21, "water09", true);
        setup(22, "water10", true);
        setup(23, "water11", true);
        setup(24, "water12", true);
        setup(25, "water13", true);
        setup(26, "road00", false);
        setup(27, "road01", false);
        setup(28, "road02", false);
        setup(29, "road03", false);
        setup(30, "road04", false);
        setup(31, "road05", false);
        setup(32, "road06", false);
        setup(33, "road07", false);
        setup(34, "road08", false);
        setup(35, "road09", false);
        setup(36, "road10", false);
        setup(37, "road11", false);
        setup(38, "road12", false);
        setup(39, "earth", false);
        setup(40, "wall", true);
        setup(41, "tree", true);
        setup(42, "hut", false);
        setup(43, "floor01", false);
        setup(44, "table01", true);
    }

    private void setup(int index, String imageName, boolean collision) {

        // Loads and scales a tile image, then sets its collision property
        UtilityTool utilityTool = new UtilityTool();

        try {
            tile[index] = new Tile();
            tile[index].image = ImageIO.read(getClass().getResourceAsStream("/tiles/" + imageName + ".png"));
            tile[index].image = utilityTool.scaleImage(tile[index].image, gamePanel.tileSize, gamePanel.tileSize);
            tile[index].collision = collision;

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadMap(String filePath, int map) {

        // Loads the tile map from a text file into the world map array
        try (BufferedReader bufferedReader = new BufferedReader(
                new InputStreamReader(getClass().getResourceAsStream(filePath)))) {

            for (int row = 0; row < gamePanel.maxWorldRows; row++) {
                String[] numbers = bufferedReader.readLine().split(" ");

                for (int column = 0; column < gamePanel.maxWorldColumns; column++)
                    mapTileNumber[map][column][row] = Integer.parseInt(numbers[column]);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void draw(Graphics2D graphics2D) {

        for (int row = 0; row < gamePanel.maxWorldRows; row++) {
            for (int column = 0; column < gamePanel.maxWorldColumns; column++) {

                // Calculates the tile's world position and its corresponding screen position relative to the player
                int tileNumber = mapTileNumber[gamePanel.currentMap][column][row];
                int worldX = column * gamePanel.tileSize;
                int worldY = row * gamePanel.tileSize;
                int screenX = worldX - gamePanel.player.worldX + gamePanel.player.screenX;
                int screenY = worldY - gamePanel.player.worldY + gamePanel.player.screenY;

                // Renders only tiles within the camera's visible area
                if (worldX + gamePanel.tileSize > gamePanel.player.worldX - gamePanel.player.screenX &&
                        worldX - gamePanel.tileSize < gamePanel.player.worldX + gamePanel.player.screenX &&
                        worldY + gamePanel.tileSize > gamePanel.player.worldY - gamePanel.player.screenY &&
                        worldY - gamePanel.tileSize < gamePanel.player.worldY + gamePanel.player.screenY)

                    graphics2D.drawImage(tile[tileNumber].image, screenX, screenY, gamePanel.tileSize, gamePanel.tileSize, null);
            }
        }

        // [DEBUG] Draw pathfinding path
        graphics2D.setColor(new Color(255, 0, 0, 70));
        for (int i = 0; i < gamePanel.pathFinder.pathList.size(); i++) {
            int worldX = gamePanel.pathFinder.pathList.get(i).column * gamePanel.tileSize;
            int worldY = gamePanel.pathFinder.pathList.get(i).row * gamePanel.tileSize;
            int screenX = worldX - gamePanel.player.worldX + gamePanel.player.screenX;
            int screenY = worldY - gamePanel.player.worldY + gamePanel.player.screenY;
            graphics2D.fillRect(screenX, screenY, gamePanel.tileSize, gamePanel.tileSize);
        }
    }
}
