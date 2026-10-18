package object;

import javax.imageio.ImageIO;
import java.io.IOException;

public class OBJECT_Chest extends SuperObject {

    public OBJECT_Chest() {

        name = "Chest";

        try {
            image = ImageIO.read(getClass().getResourceAsStream("/objects/chest.png"));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
