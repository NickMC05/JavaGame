package object;

import javax.imageio.ImageIO;
import java.io.IOException;

public class OBJECT_Door extends SuperObject {

    public OBJECT_Door() {

        name = "Door";

        try {
            image = ImageIO.read(getClass().getResourceAsStream("/objects/door.png"));

        } catch (IOException e) {
            e.printStackTrace();
        }

        collision = true;
    }
}
