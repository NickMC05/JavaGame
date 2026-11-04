package tile_interactive;

import entity.Entity;
import main.GamePanel;
import object.pickupOnly.OBJECT_Coin_Bronze;
import object.pickupOnly.OBJECT_Heart;
import object.pickupOnly.OBJECT_ManaCrystal;

import java.awt.*;
import java.util.Random;

public class INTERACTIVETILE_DestructibleWall extends InteractiveTile {

    GamePanel gamePanel;

    public INTERACTIVETILE_DestructibleWall(GamePanel gamePanel, int column, int row) {

        super(gamePanel, column, row);
        this.gamePanel = gamePanel;

        this.worldX = gamePanel.tileSize * column;
        this.worldY = gamePanel.tileSize * row;

        down1 = setup("/tiles_interactive/destructiblewall", gamePanel.tileSize, gamePanel.tileSize);
        destructible = true;
        life = 2;
    }

    public boolean isCorrectItem(Entity entity) {

        boolean isCorrectItem = false;

        if (entity.currentWeapon.type == Type.pickaxe)
            isCorrectItem = true;

        return isCorrectItem;
    }

    public void playSoundEffect() { gamePanel.playSoundEffect(20); }

    public InteractiveTile getDestroyedForm() { return null; }

    public Color getParticleColor() { return new Color(65, 65, 65); }

    public int getParticleSize() { return 6; }

    public int getParticleSpeed() { return 1; }

    public int getParticleMaxLife() { return 20; }

    public void checkDrop() {

        // Cast a die
        int i = new Random().nextInt(4);

        // Set the monster drop
        switch (i) {
            case 0, 1 -> dropItem(new OBJECT_Coin_Bronze(gamePanel));
            case 2    -> dropItem(new OBJECT_Heart(gamePanel));
            case 3    -> dropItem(new OBJECT_ManaCrystal(gamePanel));
        }
    }
}
