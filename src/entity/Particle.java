package entity;

import main.GamePanel;

import java.awt.*;

public class Particle extends Entity {

    Entity generator;
    Color color;
    int size;
    int xDirection;
    int yDirection;

    public Particle(GamePanel gamePanel, Entity generator, Color color, int size,
                    int speed, int maxLife, int xDirection, int yDirection) {

        super(gamePanel);

        this.generator = generator;
        this.color = color;
        this.size = size;
        this.speed = speed;
        this.maxLife = maxLife;
        this.xDirection = xDirection;
        this.yDirection = yDirection;

        life = maxLife;
        int offset = (gamePanel.tileSize / 2) - (size / 2);
        worldX = generator.worldX + offset;
        worldY = generator.worldY + offset;
    }

    public void update() {

        life--;

        if (life < maxLife/3)
            yDirection++;

        worldX += xDirection * speed;
        worldY += yDirection * speed;

        if (life <= 0)
            alive = false;
    }

    public void draw(Graphics2D graphics2D) {

        int screenX = worldX - gamePanel.player.worldX + gamePanel.player.screenX;
        int screenY = worldY - gamePanel.player.worldY + gamePanel.player.screenY;

        graphics2D.setColor(color);
        graphics2D.fillRect(screenX, screenY, size, size);
    }
}
