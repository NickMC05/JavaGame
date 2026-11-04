package main;

import ai.PathFinder;
import data.SaveLoad;
import entity.Entity;
import entity.EntityGenerator;
import entity.Player;
import environment.EnvironmentManager;
import tile.Map;
import tile.TileManager;
import tile_interactive.InteractiveTile;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class GamePanel extends JPanel implements Runnable {

    // Screen settings
    final int originalTileSize = 16;
    final int scale = 3;

    public final int tileSize = originalTileSize * scale;
    public final int maxScreenColumns = 20;
    public final int maxScreenRows = 12;
    public final int screenWidth = tileSize * maxScreenColumns;    // 768 pixels
    public final int screenHeight = tileSize * maxScreenRows;      // 576 pixels

    // World settings
    public int maxWorldColumns = 50;
    public int maxWorldRows = 50;
    public final int maxMap = 10;
    // public int currentMap = 0;
    // [TEST]
    public int currentMap = 2;

    // Full screen
    int screenWidth2 = screenWidth;
    int screenHeight2 = screenHeight;
    BufferedImage temporaryScreen;
    Graphics2D graphics2D;
    public boolean fullScreenOn = false;

    // FPS
    int FPS = 60;

    // System
    public TileManager tileManager = new TileManager(this);
    public KeyHandler keyHandler = new KeyHandler(this);
    Sound music = new Sound();
    Sound soundEffect = new Sound();
    public CollisionChecker collisionChecker = new CollisionChecker(this);
    public AssetSetter assetSetter = new AssetSetter(this);
    public UI ui = new UI(this);
    public EventHandler eventHandler = new EventHandler(this);
    Config config = new Config(this);
    public PathFinder pathFinder = new PathFinder(this);
    EnvironmentManager environmentManager = new EnvironmentManager(this);
    Map map = new Map(this);
    SaveLoad saveLoad = new SaveLoad(this);
    public EntityGenerator entityGenerator = new EntityGenerator(this);
    public CutsceneManager cutsceneManager = new CutsceneManager(this);
    Thread gameThread;

    // Entity and object
    public Player player = new Player(this, keyHandler);
    public Entity object[][] = new Entity[maxMap][20];
    public Entity npc[][] = new Entity[maxMap][10];
    public Entity monster[][] = new Entity[maxMap][20];
    public InteractiveTile interactiveTile[][] = new InteractiveTile[maxMap][50];
    public Entity projectile[][] = new Entity[maxMap][20];
    public ArrayList<Entity> particleList = new ArrayList<>();
    ArrayList<Entity> entityList = new ArrayList<>();

    // Game state
    public enum GameState {
        title,
        play,
        pause,
        dialogue,
        character,
        options,
        gameOver,
        transition,
        trade,
        sleep,
        map,
        cutscene
    }
    public GameState gameState;

    // Others
    public boolean bossBattleOn = false;

    // Area
    public enum Area {
        outside,
        indoor,
        dungeon
    }
    public Area currentArea;
    public Area nextArea;

    public GamePanel() {

        // Game panel setup
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyHandler);
        this.setFocusable(true);
    }

    public void setupGame() {

        assetSetter.setObject();
        assetSetter.setNPC();
        assetSetter.setMonster();
        assetSetter.setInteractiveTile();

        environmentManager.setup();

        gameState = GameState.title;
        // currentArea = Area.outside;
        // [TEST]
        currentArea = Area.dungeon;

        temporaryScreen = new BufferedImage(screenWidth, screenHeight, BufferedImage.TYPE_INT_ARGB);
        graphics2D = (Graphics2D) temporaryScreen.getGraphics();

        if (fullScreenOn)
            setFullScreen();
    }

    public void startGameThread() {

        // Run game thread
        gameThread = new Thread(this);
        gameThread.start();
    }

    public void resetGame(boolean restart) {

        stopMusic();
        currentArea = Area.outside;
        removeTempEntity();
        bossBattleOn = false;
        player.setDefaultPositions();
        player.restoreStatus();
        player.resetCounter();
        assetSetter.setNPC();
        assetSetter.setMonster();

        if (restart) {

            player.setDefaultValues();
            assetSetter.setObject();
            assetSetter.setInteractiveTile();
            environmentManager.lighting.resetDay();
        }
    }

    public void setFullScreen() {

        // Get local screen device
        GraphicsEnvironment graphicsEnvironment = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice graphicsDevice = graphicsEnvironment.getDefaultScreenDevice();
        graphicsDevice.setFullScreenWindow(Main.window);

        // Get full screen width and height
        screenWidth2 = Main.window.getWidth();
        screenHeight2 = Main.window.getHeight();
    }

    @Override
    public void run() {

        double drawInterval = 1000000000.0/FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;
        long timer = 0;

        // Game loop
        while (gameThread != null) {

            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            timer += (currentTime - lastTime);
            lastTime = currentTime;

            if (delta >= 1) {
                update();
                drawToTemporaryScreen();
                drawToScreen();
                delta--;
            }

            // Display FPS on log
            if (timer >= 1000000000)
                timer = 0;
        }
    }

    private void update() {

        if (gameState == GameState.play) {

            // Player
            player.update();

            // NPC
            for (int i = 0; i < npc[1].length; i++) {
                if (npc[currentMap][i] != null)
                    npc[currentMap][i].update();
            }

            // Monster
            for (int i = 0; i < monster[1].length; i++) {
                if (monster[currentMap][i] != null) {
                    if (monster[currentMap][i].alive && !monster[currentMap][i].dying) {
                        monster[currentMap][i].update();
                    }
                    else if (!monster[currentMap][i].alive) {
                        monster[currentMap][i].checkDrop();
                        monster[currentMap][i] = null;
                    }
                }
            }

            // Projectile
            for (int i = 0; i < projectile[1].length; i++) {
                if (projectile[currentMap][i] != null) {
                    if (projectile[currentMap][i].alive)
                        projectile[currentMap][i].update();
                    else if (!projectile[currentMap][i].alive)
                        projectile[currentMap][i] = null;
                }
            }

            // Particle
            for (int i = 0; i < particleList.size(); i++) {
                if (particleList.get(i) != null) {
                    if (particleList.get(i).alive)
                        particleList.get(i).update();
                    else if (!particleList.get(i).alive)
                        particleList.remove(i);
                }
            }

            // Interactive tile
            for (int i = 0; i < interactiveTile[1].length; i++) {
                if (interactiveTile[currentMap][i] != null)
                    interactiveTile[currentMap][i].update();
            }

            // Environment
            environmentManager.update();
        }
    }

    public void drawToTemporaryScreen() {

        // [DEBUG]
        long drawStart = 0;
        if (keyHandler.showDebugText)
            drawStart = System.nanoTime();

        // Title screen
        if (gameState == GameState.title) {

            ui.draw(graphics2D);

        // Map screen
        } else if (gameState == GameState.map) {

            map.drawFullMapScreen(graphics2D);

        // Others
        } else {

            // Tile
            tileManager.draw(graphics2D);

            // Interactive tile
            for (int i = 0; i < interactiveTile[1].length; i++) {
                if (interactiveTile[currentMap][i] != null)
                    interactiveTile[currentMap][i].draw(graphics2D);
            }

            // Add entities to the list
            entityList.add(player);

            for (int i = 0; i < npc[1].length; i++) {
                if (npc[currentMap][i] != null)
                    entityList.add(npc[currentMap][i]);
            }
            for (int i = 0; i < object[1].length; i++) {
                if (object[currentMap][i] != null)
                    entityList.add(object[currentMap][i]);
            }
            for (int i = 0; i < monster[1].length; i++) {
                if (monster[currentMap][i] != null)
                    entityList.add(monster[currentMap][i]);
            }
            for (int i = 0; i < projectile[1].length; i++) {
                if (projectile[currentMap][i] != null)
                    entityList.add(projectile[currentMap][i]);
            }
            for (int i = 0; i < particleList.size(); i++) {
                if (particleList.get(i) != null)
                    entityList.add(particleList.get(i));
            }

            // Sort
            Collections.sort(entityList, new Comparator<Entity>() {
                @Override
                public int compare(Entity entity1, Entity entity2) {
                    int result = Integer.compare(entity1.worldY, entity2.worldY);
                    return result;
                }
            });

            // Draw entities
            for (int i = 0; i < entityList.size(); i++)
                entityList.get(i).draw(graphics2D);

            // Empty entity list
            entityList.clear();

            // Environment
            environmentManager.draw(graphics2D);

            // Minimap
            map.drawMiniMap(graphics2D);

            // Cutscene
            cutsceneManager.draw(graphics2D);

            // UI
            ui.draw(graphics2D);
        }

        // [DEBUG] Debug panel
        if (keyHandler.showDebugText) {

            long drawEnd = System.nanoTime();
            long passed = drawEnd - drawStart;

            graphics2D.setFont(new Font("Arial", Font.PLAIN, 20));
            graphics2D.setColor(Color.white);

            int x = 10;
            int y = 400;
            int lineHeight = 20;

            // [DEBUG] Character position
            graphics2D.drawString("WorldX:" + player.worldX, x, y);
            y += lineHeight;
            graphics2D.drawString("WorldY:" + player.worldY, x, y);
            y += lineHeight;
            graphics2D.drawString("Column:" + (player.worldX+player.solidArea.x)/tileSize, x, y);
            y += lineHeight;
            graphics2D.drawString("Row:" + (player.worldY+player.solidArea.y)/tileSize, x, y);
            y += lineHeight;
            graphics2D.drawString("God Mode:" + keyHandler.godModeOn, x, y);
            y += lineHeight;

            // [DEBUG] Draw time
            graphics2D.drawString("Draw Time:" + passed, x, y);
        }
    }

    public void drawToScreen() {

        Graphics graphics = getGraphics();
        graphics.drawImage(temporaryScreen, 0, 0, screenWidth2, screenHeight2, null);
        graphics.dispose();
    }

    public void playMusic(int index) {

        music.setFile(index);
        music.play();
        music.loop();
    }

    public void stopMusic() {

        music.stop();
    }

    public void playSoundEffect(int index) {

        soundEffect.setFile(index);
        soundEffect.play();
    }

    public void changeArea() {

        if (nextArea != currentArea) {

            stopMusic();

            switch (nextArea) {

                case outside -> playMusic(0);
                case indoor  -> playMusic(18);
                case dungeon -> playMusic(19);
            }

            assetSetter.setNPC();
        }

        currentArea = nextArea;
        assetSetter.setMonster();
    }

    public void removeTempEntity() {

        for (int mapNumber = 0; mapNumber < maxMap; mapNumber++) {

            for (int i = 0; i < object[1].length; i++) {

                if (object[mapNumber][i] != null && object[mapNumber][i].temp)
                    object[mapNumber][i] = null;
            }
        }
    }
}
