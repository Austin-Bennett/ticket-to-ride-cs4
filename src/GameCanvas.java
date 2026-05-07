import java.awt.*;
import java.awt.event.KeyListener;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;
import java.util.HashMap;

public class GameCanvas extends Canvas {
    ArrayList<GameObject> objects = new ArrayList<>();
    Font font;

    //array of paths, a path is an array of lines, a line is an array of points
    float[][][][] blue_paths = {
            {
                { { 136.0f, 423.0f }, { 136.0f, 448.0f } },
                { { 137.0f, 467.0f }, { 137.0f, 508.0f } },
                { { 138.0f, 525.0f }, { 140.0f, 568.0f } },
                { { 139.0f, 584.0f }, { 135.0f, 629.0f } },
                { { 138.0f, 645.0f }, { 138.0f, 687.0f } },
            },
            {
                { { 470.0f, 142.0f }, { 483.0f, 102.0f } },
                { { 484.0f, 84.0f }, { 492.0f, 43.0f } },
                { { 498.0f, 541.0f }, { 545.0f, 541.0f } },
            }
    };
    float[][][][] green_paths = {
            {
                    { { 381.0f, 720.0f }, { 411.0f, 694.0f } },
                    { { 425.0f, 681.0f }, { 457.0f, 652.0f } },
                    { { 468.0f, 643.0f }, { 506.0f, 578.0f } },
            },
            {
                    { { 637.0f, 355.0f }, { 632.0f, 315.0f } },
                    { { 629.0f, 298.0f }, { 620.0f, 253.0f } },
                    { { 615.0f, 237.0f }, { 608.0f, 193.0f } },
                    { { 606.0f, 178.0f }, { 596.0f, 137.0f } },
            }
    };
    float[][][][] purple_paths = {
            {
                    { { 156.0f, 706.0f }, { 193.0f, 679.0f } },
                    { { 206.0f, 669.0f }, { 242.0f, 644.0f } },
                    { { 257.0f, 634.0f }, { 293.0f, 608.0f } },
            },
            {
                    { { 203.0f, 202.0f }, { 232.0f, 213.0f } },
                    { { 246.0f, 215.0f }, { 291.0f, 223.0f } },
            },
            {
                    { { 357.0f, 227.0f }, { 392.0f, 203.0f } },
                    { { 406.0f, 193.0f }, { 444.0f, 173.0f } },
            },
    };
    float[][][][] red_paths = {
            {
                    { { 333.0f, 556.0f }, { 356.0f, 516.0f } },
                    { { 363.0f, 503.0f }, { 387.0f, 467.0f } },
                    { { 394.0f, 450.0f }, { 415.0f, 413.0f } },
                    { { 422.0f, 398.0f }, { 443.0f, 361.0f } },
                    { { 453.0f, 349.0f }, { 454.0f, 306.0f } },
                    { { 458.0f, 290.0f }, { 460.0f, 246.0f } },
                    { { 461.0f, 229.0f }, { 463.0f, 208.0f } },
            },
            {
                    { { 577.0f, 91.0f }, { 550.0f, 57.0f } },
                    { { 538.0f, 46.0f }, { 528.0f, 32.0f } },
            },
            {
                    { { 157.0f, 223.0f }, { 150.0f, 254.0f } },
                    { { 152.0f, 274.0f }, { 144.0f, 314.0f } },
                    { { 140.0f, 331.0f }, { 138.0f, 376.0f } },
            }
    };

    public GameCanvas() {
        this.font = new Font("Arial", Font.PLAIN, 20);
    }


    @Override
    public void paint(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        HashMap<HashMap<Integer, HashMap<Integer, Integer>>, HashMap<HashMap<Integer, Integer>, HashMap<Integer, Integer>>> the_hash = new HashMap<>();

        the_hash.put(new HashMap<>(), new HashMap<>());

        for (GameObject o: objects) {
            o.paint(g2d);
        }
    }

    public void update(float dt) {

        for (GameObject o: objects) {
            o.update(dt);
        }

        this.repaint();
    }

    public void remove(GameObject o) {

        //find 'o'
        //swap remove it with the back
        for (int i = 0; i < objects.size(); i++) {
            if (objects.get(i) == o) {
                var last = objects.getLast();
                objects.set(i, last);
                objects.removeLast();



                if (o instanceof MouseMotionListener ml) {
                    this.removeMouseMotionListener(ml);
                }
                if (o instanceof MouseListener ml) {
                    this.removeMouseListener(ml);
                }
                if (o instanceof KeyListener kl) {
                    this.removeKeyListener(kl);
                }


                break;
            }
        }


    }

    public void add(GameObject o) {
        objects.add(o);
        o.canvas = this;

        if (o instanceof MouseMotionListener ml) {
            this.addMouseMotionListener(ml);
        }
        if (o instanceof MouseListener ml) {
            this.addMouseListener(ml);
        }
        if (o instanceof KeyListener kl) {
            this.addKeyListener(kl);
        }
    }
}
