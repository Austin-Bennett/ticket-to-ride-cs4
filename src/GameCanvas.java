import java.awt.*;
import java.util.ArrayList;

public class GameCanvas extends Canvas {
    ArrayList<GameObject> objects = new ArrayList<>();


    public GameCanvas() {

    }


    @Override
    public void paint(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        for (GameObject o: objects) {
            o.paint(g2d);
        }
    }

    public void update(float dt) {
        this.repaint();

        for (GameObject o: objects) {
            o.update(dt);
        }
    }
}
