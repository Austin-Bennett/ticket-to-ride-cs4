import javax.swing.*;
import java.awt.*;

class Main extends JPanel implements Runnable {
    JFrame window;
    GameCanvas canvas;


    public Main() {
        window = new JFrame("Ticket To Ride");
        canvas = new GameCanvas();

        window.setSize(800, 600);

        window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        window.add(canvas);

        window.setResizable(false);


        window.setVisible(true);
    }

    @Override
    public void run() {

    }

    static void main() {
        new Thread(new Main()).start();
    }
}