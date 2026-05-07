import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class SimpleImageObject extends GameObject {

    BufferedImage image;
    float w;
    float h;


    public SimpleImageObject(float x, float y, float w, float h, String image_path) {
        super(x, y);
        this.w = w;
        this.h = h;

        try {
            image = ImageIO.read(new File(image_path));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public void paint(Graphics2D graphics) {
        graphics.drawImage(image, (int) x, (int) y, (int) w, (int) h, null);
    }

    @Override
    public void update(float dt) {}
}
