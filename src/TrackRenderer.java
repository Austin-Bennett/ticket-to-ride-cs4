import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class TrackRenderer extends GameObject implements MouseListener {
    private final GameState state;
    private static final int CAR_H = 9;

    public TrackRenderer(GameState state) {
        super(0, 0);
        this.state = state;
    }

    @Override
    public void paint(Graphics2D g) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        for (Route route : state.routes) {
            if (route == state.selectedRoute) {
                drawRoute(g, route, Color.YELLOW);
            } else if (route.owner != null) {
                drawRoute(g, route, route.owner.getJavaColor());
            }
        }
    }

    private void drawRoute(Graphics2D g, Route route, Color color) {
        for (float[][] seg : route.segments) {
            float x1 = seg[0][0], y1 = seg[0][1];
            float x2 = seg[1][0], y2 = seg[1][1];
            float cx = (x1 + x2) / 2f;
            float cy = (y1 + y2) / 2f;
            float dx = x2 - x1, dy = y2 - y1;
            float len = (float) Math.sqrt(dx * dx + dy * dy);
            float angle = (float) Math.atan2(dy, dx);

            Graphics2D g2 = (Graphics2D) g.create();
            g2.translate(cx, cy);
            g2.rotate(angle);

            int rw = Math.max(4, (int)(len * 0.82f));
            g2.setColor(color);
            g2.fillRoundRect(-rw / 2, -CAR_H / 2, rw, CAR_H, 4, 4);
            g2.setColor(color.darker().darker());
            g2.setStroke(new BasicStroke(1f));
            g2.drawRoundRect(-rw / 2, -CAR_H / 2, rw, CAR_H, 4, 4);

            g2.dispose();
        }
    }

    @Override
    public void update(float dt) {}

    @Override
    public void mouseClicked(MouseEvent e) {
        if (state.gameOver) return;
        float mx = e.getX(), my = e.getY();
        if (mx >= 700) return; // clicked the sidebar — let GameUI handle it
        for (Route route : state.routes) {
            if (route.owner == null && route.containsPoint(mx, my, 22f)) {
                state.selectedRoute = (state.selectedRoute == route) ? null : route;
                return;
            }
        }
        state.selectedRoute = null;
    }

    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
}
