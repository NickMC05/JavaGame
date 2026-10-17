package tile;

import main.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class TileManager {

    GamePanel gamePanel;
    Tile[] tile;
    int mapTileNumber[][];

    public TileManager(GamePanel gamePanel) {

        this.gamePanel = gamePanel;

        // TODO: remove magic number (number of types for tile)
        tile = new Tile[10];
        mapTileNumber = new int[gamePanel.maxScreenColumns][gamePanel.maxScreenRows];

        getTileImage();
        loadMap();
    }

    public void getTileImage() {

        try {
            // TODO: make it less hardcoded for maintainability if possible

            // 0: Grass
            tile[0] = new Tile();
            tile[0].image = ImageIO.read(getClass().getResourceAsStream("/tiles/grass01.png"));

            // 1: Wall
            tile[1] = new Tile();
            tile[1].image = ImageIO.read(getClass().getResourceAsStream("/tiles/wall.png"));

            // 2: Water
            tile[2] = new Tile();
            tile[2].image = ImageIO.read(getClass().getResourceAsStream("/tiles/water01.png"));

        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    public void loadMap() {

        try {
            InputStream inputStream = getClass().getResourceAsStream("/maps/map01.txt");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));

            int column = 0;
            int row = 0;

            while (column < gamePanel.maxScreenColumns && row < gamePanel.maxScreenRows) {

                String line = bufferedReader.readLine();

                while (column < gamePanel.maxScreenColumns) {

                    String numbers[] = line.split(" ");
                    int number = Integer.parseInt(numbers[column]);

                    mapTileNumber[column][row] = number;

                    column++;
                }

                if (column == gamePanel.maxScreenColumns) {

                    column = 0;
                    row++;
                }
            }

            bufferedReader.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void draw(Graphics2D graphics2D) {

        int column = 0;
        int row = 0;
        int x = 0;
        int y = 0;

        while (column < gamePanel.maxScreenColumns && row < gamePanel.maxScreenRows) {

            int tileNumber = mapTileNumber[column][row];

            graphics2D.drawImage(tile[tileNumber].image, x, y, gamePanel.tileSize, gamePanel.tileSize, null);

            column++;
            x += gamePanel.tileSize;

            if (column == gamePanel.maxScreenColumns) {

                column = 0;
                x = 0;
                row++;
                y += gamePanel.tileSize;
            }
        }
    }
}
