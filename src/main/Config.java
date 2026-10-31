package main;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class Config {

    GamePanel gamePanel;

    public Config(GamePanel gamePanel) {

        this.gamePanel = gamePanel;
    }

    public void saveConfig() {

        try {

            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter("config.txt"));

            // Full screen
            if (gamePanel.fullScreenOn)
                bufferedWriter.write("On");
            else
                bufferedWriter.write("Off");
            bufferedWriter.newLine();

            // Music volume
            bufferedWriter.write(String.valueOf(gamePanel.music.volumeScale));
            bufferedWriter.newLine();

            // Sound effect volume
            bufferedWriter.write(String.valueOf(gamePanel.soundEffect.volumeScale));
            bufferedWriter.newLine();

            bufferedWriter.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void loadConfig() {

        try {

            BufferedReader bufferedReader = new BufferedReader(new FileReader("config.txt"));
            String string = bufferedReader.readLine();

            // Full screen
            if (string.equals("On"))
                gamePanel.fullScreenOn = true;
            else
                gamePanel.fullScreenOn = false;

            // Music volume
            string = bufferedReader.readLine();
            gamePanel.music.volumeScale = Integer.parseInt(string);

            // Sound effect volume
            string = bufferedReader.readLine();
            gamePanel.soundEffect.volumeScale = Integer.parseInt(string);

            bufferedReader.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
