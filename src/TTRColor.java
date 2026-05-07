import java.awt.*;

public enum TTRColor {
    BLUE,
    GREEN,
    PURPLE,
    RED;

    public int getId() {
        switch (this) {
            case BLUE -> {
                return 0;
            }
            case GREEN -> {
                return 1;
            }
            case PURPLE -> {
                return 2;
            }
            case RED -> {
                return 3;
            }
        }
        return 0;
    }
}
