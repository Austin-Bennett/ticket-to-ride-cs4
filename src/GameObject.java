import java.awt.*;

public abstract class GameObject extends Component {
    public float x;
    public float y;
    public GameCanvas canvas;

    public GameObject(float x, float y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void paint(Graphics g) {
        this.paint((Graphics2D) g);
    }

    public abstract void paint(Graphics2D graphics);

    public abstract void update(float dt);
}
