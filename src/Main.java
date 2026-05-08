import javax.swing.*;
import java.awt.BufferCapabilities;
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;

class Main extends JPanel implements Runnable {
    JFrame window;
    GameCanvas canvas;

    public Main() {
        window = new JFrame("Ticket To Ride");
        canvas = new GameCanvas();

        window.setSize(1100, 830);
        window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        window.add(canvas);
        window.setResizable(false);
        window.setVisible(true);
    }

    @Override
    public void run() {
        canvas.add(new SimpleImageObject(100, 0, 600, 780, "resources/ticket_to_ride_map.png"));

        GameState state = new GameState(
            canvas.blue_paths, canvas.green_paths,
            canvas.purple_paths, canvas.red_paths
        );

        canvas.add(new TrackRenderer(state));
        canvas.add(new GameUI(state));

        canvas.createBufferStrategy(2);
        BufferStrategy bs = canvas.getBufferStrategy();

        while (window.isVisible()) {
            for (GameObject o : canvas.objects) o.update(0.0f);

            Graphics2D g = (Graphics2D) bs.getDrawGraphics();
            canvas.paint(g);
            g.dispose();
            bs.show();

            try {
                Thread.sleep(1000 / 60);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    static void main() {
        new Thread(new Main()).start();
    }
}
