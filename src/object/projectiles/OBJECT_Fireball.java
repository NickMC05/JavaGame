package object.projectiles;

import entity.Entity;
import entity.Projectile;
import main.GamePanel;

import java.awt.*;

public class OBJECT_Fireball extends Projectile {

    public static final String objectName = "Fireball";

    GamePanel gamePanel;

    public OBJECT_Fireball(GamePanel gamePanel) {

        super(gamePanel);
        this.gamePanel = gamePanel;

        name = objectName;
        speed = 10;
        maxLife = 80;
        life = maxLife;
        attack = 2;
        useCost = 1;
        alive = false;
        getImage();
    }

    public void getImage() {

        up1 = setup("/projectile/fireball_up_1", gamePanel.tileSize, gamePanel.tileSize);
        up2 = setup("/projectile/fireball_up_2", gamePanel.tileSize, gamePanel.tileSize);
        down1 = setup("/projectile/fireball_down_1", gamePanel.tileSize, gamePanel.tileSize);
        down2 = setup("/projectile/fireball_down_2", gamePanel.tileSize, gamePanel.tileSize);
        left1 = setup("/projectile/fireball_left_1", gamePanel.tileSize, gamePanel.tileSize);
        left2 = setup("/projectile/fireball_left_2", gamePanel.tileSize, gamePanel.tileSize);
        right1 = setup("/projectile/fireball_right_1", gamePanel.tileSize, gamePanel.tileSize);
        right2 = setup("/projectile/fireball_right_2", gamePanel.tileSize, gamePanel.tileSize);
    }

    public Color getParticleColor() {
        return new Color(240, 50, 0);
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
