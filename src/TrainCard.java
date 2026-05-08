import java.awt.Color;

public enum TrainCard {
    BLUE, GREEN, PURPLE, RED, WILD;

    public Color getDisplayColor() {
        return switch (this) {
            case BLUE   -> new Color(60, 120, 220);
            case GREEN  -> new Color(50, 180, 80);
            case PURPLE -> new Color(140, 60, 200);
            case RED    -> new Color(220, 50, 50);
            case WILD   -> new Color(220, 200, 50);
        };
    }

    public String getImagePath() {
        return switch (this) {
            case BLUE   -> "resources/blue_card.png";
            case GREEN  -> "resources/green_card.png";
            case PURPLE -> "resources/purple_card.png";
            case RED    -> "resources/red_card.png";
            case WILD   -> "resources/wild_card.png";
        };
    }
}
