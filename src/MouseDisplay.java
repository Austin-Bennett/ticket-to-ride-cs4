import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class MouseDisplay extends GameObject implements MouseMotionListener {

    int mx;
    int my;

    public MouseDisplay(float x, float y) {
        super(x, y);
    }

    @Override
    public void paint(Graphics2D graphics) {
        graphics.setFont(canvas.font);
        graphics.setColor(Color.BLACK);

        graphics.drawString(String.format("(%d, %d)", mx, my), x, y);
    }

    @Override
    public void update(float dt) {

    }

    @Override
    public void mouseDragged(MouseEvent e) {
        mx = e.getX();
        my = e.getY();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        mx = e.getX();
        my = e.getY();
    }
}
