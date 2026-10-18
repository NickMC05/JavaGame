package object;

import javax.imageio.ImageIO;
import java.io.IOException;

public class OBJECT_Key extends SuperObject {

    public OBJECT_Key() {

        name = "Key";

        try {
            image = ImageIO.read(getClass().getResourceAsStream("/objects/key.png"));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
