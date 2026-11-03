package object.projectiles;

import entity.Projectile;
import main.GamePanel;

import java.awt.*;

public class OBJECT_Rock extends Projectile {

    public static final String objectName = "Rock";

    GamePanel gamePanel;

    public OBJECT_Rock(GamePanel gamePanel) {

        super(gamePanel);
        this.gamePanel = gamePanel;

        name = objectName;
        speed = 8;
        maxLife = 80;
        life = maxLife;
        attack = 2;
        useCost = 1;
        alive = false;
        getImage();
    }

    public void getImage() {

        up1 = setup("/projectile/rock_down_1", gamePanel.tileSize, gamePanel.tileSize);
        up2 = setup("/projectile/rock_down_1", gamePanel.tileSize, gamePanel.tileSize);
        down1 = setup("/projectile/rock_down_1", gamePanel.tileSize, gamePanel.tileSize);
        down2 = setup("/projectile/rock_down_1", gamePanel.tileSize, gamePanel.tileSize);
        left1 = setup("/projectile/rock_down_1", gamePanel.tileSize, gamePanel.tileSize);
        left2 = setup("/projectile/rock_down_1", gamePanel.tileSize, gamePanel.tileSize);
        right1 = setup("/projectile/rock_down_1", gamePanel.tileSize, gamePanel.tileSize);
        right2 = setup("/projectile/rock_down_1", gamePanel.tileSize, gamePanel.tileSize);
    }

    public Color getParticleColor() {
        return new Color(40, 50, 0);
    }

    public int getParticleSize() {
        return 10;
    }

    public int getParticleSpeed() {
        return 1;
    }

    public int getParticleMaxLife() {
        return 20;
    }
}
