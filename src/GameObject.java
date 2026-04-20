import java.awt.*;

public abstract class GameObject extends Component {


    @Override
    public void paint(Graphics g) {
        this.paint((Graphics2D) g);
    }

    public abstract void paint(Graphics2D graphics);

    public abstract void update(float dt);
}
