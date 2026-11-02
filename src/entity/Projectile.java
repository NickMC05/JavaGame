package entity;

import main.GamePanel;

public class Projectile extends Entity {

    Entity user;

    public Projectile(GamePanel gamePanel) {

        super(gamePanel);
    }

    public void set(int worldX, int worldY, String direction, boolean alive, Entity user) {

        this.worldX = worldX;
        this.worldY = worldY;
        this.direction = direction;
        this.alive = alive;
        this.user = user;
        this.life = this.maxLife;
    }

    public void update() {

        // Collision
        if (user == gamePanel.player) {
            int monsterIndex = gamePanel.collisionChecker.checkEntity(this, gamePanel.monster);
            if (monsterIndex != 999) {
                gamePanel.player.damageMonster(monsterIndex, this, attack, knockBackPower);
                generateParticle(user.projectile, gamePanel.monster[gamePanel.currentMap][monsterIndex]);
                alive = false;
            }
        }
        else {
            boolean contactPlayer = gamePanel.collisionChecker.checkPlayer(this);
            if (!gamePanel.player.invincible && contactPlayer) {
                damagePlayer(attack);
                generateParticle(user.projectile, gamePanel.player);
                alive = false;
            }
        }

        // Movement
        switch (direction) {
            case "up" -> worldY -= speed;
            case "down" -> worldY += speed;
            case "left" -> worldX -= speed;
            case "right" -> worldX += speed;
        }

        // Lifespan
        life--;
        if (life <= 0)
            alive = false;

        // Sprite animation
        spriteCounter++;

        if (spriteCounter > 12) {
            spriteNumber = (spriteNumber == 1) ? 2 : 1;
            spriteCounter = 0;
        }
    }

    public boolean haveResource(Entity user) { return user.mana >= useCost; }

    public void subtractResource(Entity user) { user.mana -= useCost; }
}
