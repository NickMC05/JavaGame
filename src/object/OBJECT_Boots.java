package object;

import javax.imageio.ImageIO;
import java.io.IOException;

public class OBJECT_Boots extends SuperObject {

    public OBJECT_Boots() {

        name = "Boots";

        try {
            image = ImageIO.read(getClass().getResourceAsStream("/objects/boots.png"));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
