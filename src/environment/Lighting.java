package environment;

import main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Lighting {

    GamePanel gamePanel;
    BufferedImage darknessFilter;
    public int dayCounter;
    public float filterAlpha = 0f;

    public enum DayState {

        day,
        dusk,
        night,
        dawn
    }
    public DayState dayState = DayState.day;

    public Lighting(GamePanel gamePanel) {

        this.gamePanel = gamePanel;
        setLightSource();
    }

    public void setLightSource() {

        // Create a buffered image
        darknessFilter = new BufferedImage(gamePanel.screenWidth, gamePanel.screenHeight, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics2D = (Graphics2D) darknessFilter.getGraphics();

        if (gamePanel.player.currentLight == null) {

            graphics2D.setColor(new Color(0, 0, 0.1f, 0.97f));
        }
        else {

            // Get the center x and y of the light circle
            int centerX = gamePanel.player.screenX + (gamePanel.tileSize / 2);
            int centerY = gamePanel.player.screenY + (gamePanel.tileSize / 2);

            // Create a gradation effect within the light circle
            Color color[] = new Color[12];
            float fraction[] = new float[12];

            color[0] = new Color(0, 0, 0.1f, 0.1f);
            color[1] = new Color(0, 0, 0.1f, 0.42f);
            color[2] = new Color(0, 0, 0.1f, 0.52f);
            color[3] = new Color(0, 0, 0.1f, 0.61f);
            color[4] = new Color(0, 0, 0.1f, 0.69f);
            color[5] = new Color(0, 0, 0.1f, 0.76f);
            color[6] = new Color(0, 0, 0.1f, 0.82f);
            color[7] = new Color(0, 0, 0.1f, 0.87f);
            color[8] = new Color(0, 0, 0.1f, 0.91f);
            color[9] = new Color(0, 0, 0.1f, 0.92f);
            color[10] = new Color(0, 0, 0.1f, 0.93f);
            color[11] = new Color(0, 0, 0.1f, 0.94f);

            fraction[0] = 0f;
            fraction[1] = 0.4f;
            fraction[2] = 0.5f;
            fraction[3] = 0.6f;
            fraction[4] = 0.65f;
            fraction[5] = 0.7f;
            fraction[6] = 0.75f;
            fraction[7] = 0.8f;
            fraction[8] = 0.85f;
            fraction[9] = 0.9f;
            fraction[10] = 0.95f;
            fraction[11] = 1f;

            // Create a gradation paint settings for the light circle
            RadialGradientPaint gradientPaint = new RadialGradientPaint(centerX, centerY, gamePanel.player.currentLight.lightRadius, fraction, color);

            // Set the gradient data on g2
            graphics2D.setPaint(gradientPaint);
        }

        graphics2D.fillRect(0, 0, gamePanel.screenWidth, gamePanel.screenHeight);

        graphics2D.dispose();
    }

    public void resetDay() {

        dayState = DayState.day;
        filterAlpha = 0f;
    }

    public void update() {

        if (gamePanel.player.lightUpdated) {
            setLightSource();
            gamePanel.player.lightUpdated = false;
        }

        // Check the state of the day
        switch (dayState) {

            case day:
                dayCounter++;
                if (dayCounter > 3600) {
                    dayState = DayState.dusk;
                    dayCounter = 0;
                }
                break;

            case dusk:
                filterAlpha += 0.001f;
                if (filterAlpha > 1f) {
                    filterAlpha = 1f;
                    dayState = DayState.night;
                }
                break;

            case night:
                dayCounter++;
                if (dayCounter > 3600) {
                    dayState = DayState.dawn;
                    dayCounter = 0;
                }
                break;

            case dawn:
                filterAlpha -= 0.001f;
                if (filterAlpha < 0f) {
                    filterAlpha = 0f;
                    dayState = DayState.day;
                }
                break;
        }
    }

    public void draw(Graphics2D graphics2D) {

        if (gamePanel.currentArea == GamePanel.Area.outside)
            graphics2D.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, filterAlpha));

        if (gamePanel.currentArea == GamePanel.Area.outside || gamePanel.currentArea == GamePanel.Area.dungeon)
            graphics2D.drawImage(darknessFilter, 0, 0, null);

        graphics2D.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));

        // [DEBUG] Show day state
        String situation = "";

        switch (dayState) {
            case day -> situation = "day";
            case dusk -> situation = "dusk";
            case night -> situation = "night";
            case dawn -> situation = "dawn";
        }

        graphics2D.setColor(Color.white);
        graphics2D.setFont(graphics2D.getFont().deriveFont(50f));
        graphics2D.drawString(situation, 800, 500);
    }
}
