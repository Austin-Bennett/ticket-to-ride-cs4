import java.awt.Color;
import java.util.EnumMap;
import java.util.Map;

public class Player {
    public final String name;
    public final TTRColor color;
    public final Map<TrainCard, Integer> hand;
    public int score;

    public Player(String name, TTRColor color) {
        this.name = name;
        this.color = color;
        this.score = 0;
        this.hand = new EnumMap<>(TrainCard.class);
        for (TrainCard tc : TrainCard.values()) hand.put(tc, 0);
    }

    public void addCard(TrainCard card) {
        hand.merge(card, 1, Integer::sum);
    }

    public int totalCards() {
        return hand.values().stream().mapToInt(Integer::intValue).sum();
    }

    public boolean canClaim(Route route) {
        if (route.owner != null) return false;
        int wilds   = hand.get(TrainCard.WILD);
        int colored = hand.get(route.requiredCard);
        return colored + wilds >= route.length;
    }

    public boolean claimRoute(Route route) {
        if (!canClaim(route)) return false;
        int colored    = hand.get(route.requiredCard);
        int useColored = Math.min(colored, route.length);
        int useWild    = route.length - useColored;
        hand.put(route.requiredCard, colored - useColored);
        hand.put(TrainCard.WILD, hand.get(TrainCard.WILD) - useWild);
        route.owner = this;
        score += route.getPoints();
        return true;
    }

    public Color getJavaColor() {
        return switch (color) {
            case BLUE   -> new Color(60, 120, 220);
            case GREEN  -> new Color(50, 180, 80);
            case PURPLE -> new Color(140, 60, 200);
            case RED    -> new Color(220, 50, 50);
        };
    }
}
