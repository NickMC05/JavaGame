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
import java.util.ArrayList;

public class TileManager {

    GamePanel gamePanel;
    public Tile[] tile;
    public int mapTileNumber[][][];
    ArrayList<String> fileNames = new ArrayList<>();
    ArrayList<String> collisionStatus = new ArrayList<>();

    public TileManager(GamePanel gamePanel) {

        this.gamePanel = gamePanel;

        // Read the data file
        InputStream inputStream = getClass().getResourceAsStream("/maps/tiledata.txt");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));

        // Getting tile names and collision info from the file
        String line;

        try {

            while ((line = bufferedReader.readLine()) != null) {

                fileNames.add(line);
                collisionStatus.add(bufferedReader.readLine());
            }

            bufferedReader.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Initialize the tile arrray based on the fileNames' size
        tile = new Tile[fileNames.size()];
        getTileImage();

        // Get the maxWorldColumns & maxWorldRows
        inputStream = getClass().getResourceAsStream("/maps/worldmap.txt");
        bufferedReader = new BufferedReader(new InputStreamReader(inputStream));

        try {

            String line2 = bufferedReader.readLine();
            String maxTile[] = line2.split(" ");

            gamePanel.maxWorldColumns = maxTile.length;
            gamePanel.maxWorldRows = maxTile.length;
            mapTileNumber = new int[gamePanel.maxMap][gamePanel.maxWorldColumns][gamePanel.maxWorldRows];

            bufferedReader.close();

        } catch (IOException e) {
            System.out.println("Exception!");
        }

        loadMap("/maps/worldmap.txt", 0);
        loadMap("/maps/indoor01.txt", 1);
        loadMap("/maps/dungeon01.txt", 2);
        loadMap("/maps/dungeon02.txt", 3);
    }

    public void getTileImage() {

        for (int i = 0; i < fileNames.size(); i++) {

            String fileName;
            boolean collision;

            // Get a file name
            fileName = fileNames.get(i);

            // Get a collision status
            if (collisionStatus.get(i).equals("true"))
                collision = true;
            else
                collision = false;

            setup(i, fileName, collision);
        }
    }

    private void setup(int index, String imageName, boolean collision) {

        // Loads and scales a tile image, then sets its collision property
        UtilityTool utilityTool = new UtilityTool();

        try {
            tile[index] = new Tile();
            tile[index].image = ImageIO.read(getClass().getResourceAsStream("/tiles/" + imageName));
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
