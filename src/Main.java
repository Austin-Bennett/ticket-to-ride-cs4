import javax.swing.*;
import java.awt.*;

class Main extends JPanel implements Runnable {
    JFrame window;
    GameCanvas canvas;


    public Main() {
        window = new JFrame("Ticket To Ride");
        canvas = new GameCanvas();

        window.setSize(800, 800);

        window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        window.add(canvas);

        window.setResizable(false);


        window.setVisible(true);
    }

    @Override
    public void run() {
        StopWatch timer = new StopWatch();

        canvas.add(new SimpleImageObject(100, 0, 600, 780, "resources/ticket_to_ride_map.png"));
        canvas.add(new MouseDisplay(20, 20));

        while (window.isVisible()) {
            float dt = timer.nanosecondsF();
            timer.reset();


            try {

                canvas.update(dt);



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