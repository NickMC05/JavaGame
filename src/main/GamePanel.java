package main;

import entity.Entity;
import entity.Player;
import object.SuperObject;
import tile.TileManager;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable {

    // Screen settings
    final int originalTileSize = 16;
    final int scale = 3;

    public final int tileSize = originalTileSize * scale;
    public final int maxScreenColumns = 16;
    public final int maxScreenRows = 12;
    public final int screenWidth = tileSize * maxScreenColumns;    // 768 pixels
    public final int screenHeight = tileSize * maxScreenRows;      // 576 pixels

    // World settings
    public final int maxWorldColumns = 50;
    public final int maxWorldRows = 50;

    // FPS
    int FPS = 60;

    // System
    TileManager tileManager = new TileManager(this);
    public KeyHandler keyHandler = new KeyHandler(this);
    Sound music = new Sound();
    Sound soundEffect = new Sound();
    public CollisionChecker collisionChecker = new CollisionChecker(this);
    public AssetSetter assetSetter = new AssetSetter(this);
    public UI ui = new UI(this);
    public EventHandler eventHandler = new EventHandler(this);
    Thread gameThread;

    // Entity and object
    public Player player = new Player(this, keyHandler);
    public SuperObject object[] = new SuperObject[10];
    public Entity npc[] = new Entity[10];

    // Game state
    public enum GameState {
        title,
        play,
        pause,
        dialogue
    }
    public GameState gameState = GameState.title;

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
    }

    public void startGameThread() {

        // Run game thread
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {

        double drawInterval = 1000000000.0/FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;
        long timer = 0;
        int drawCount = 0;

        // Game loop
        while (gameThread != null) {

            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            timer += (currentTime - lastTime);
            lastTime = currentTime;

            if (delta >= 1) {

                // Update character positions
                update();
                repaint();

                delta--;
                drawCount++;
            }

            // Display FPS on log
            if (timer >= 1000000000) {

                System.out.println("FPS:" + drawCount);
                drawCount = 0;
                timer = 0;
            }
        }
    }

    private void update() {

        if (gameState == GameState.play) {

            // Player
            player.update();

            // NPC
            for (int i = 0; i < npc.length; i++) {
                if (npc[i] != null)
                    npc[i].update();
            }
        }
    }

    // Draw a component
    public void paintComponent(Graphics graphics) {

        super.paintComponent(graphics);
        Graphics2D graphics2D = (Graphics2D) graphics;

        // Debug
        long drawStart = 0;
        if (keyHandler.checkDrawTime)
            drawStart = System.nanoTime();

        // Title screen
        if (gameState == GameState.title) {

            ui.draw(graphics2D);

        // Others
        } else {

            // Tile
            tileManager.draw(graphics2D);

            // Object
            for (int i = 0; i < object.length; i++) {
                if (object[i] != null)
                    object[i].draw(graphics2D, this);
            }

            // NPC
            for (int i = 0; i < npc.length; i++) {
                if (npc[i] != null)
                    npc[i].draw(graphics2D);
            }

            // Player
            player.draw(graphics2D);

            // UI
            ui.draw(graphics2D);
        }

        // Debug
        if (keyHandler.checkDrawTime) {
            long drawEnd = System.nanoTime();
            long passed = drawEnd - drawStart;
            graphics2D.setColor(Color.white);
            graphics2D.drawString("Draw Time: " + passed, 10, 400);
            System.out.println("Draw Time: " + passed);
        }

        graphics2D.dispose();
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
}
