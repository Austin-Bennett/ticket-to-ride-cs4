public class Route {
    public final int id;
    public final float[][][] segments;
    public final TrainCard requiredCard;
    public final int length;
    public Player owner;

    public Route(int id, float[][][] segments, TrainCard requiredCard) {
        this.id = id;
        this.segments = segments;
        this.requiredCard = requiredCard;
        this.length = segments.length;
        this.owner = null;
    }

    public boolean containsPoint(float px, float py, float radius) {
        for (float[][] seg : segments) {
            float mx = (seg[0][0] + seg[1][0]) / 2f;
            float my = (seg[0][1] + seg[1][1]) / 2f;
            float dx = px - mx, dy = py - my;
            if (dx * dx + dy * dy <= radius * radius) return true;
        }
        return false;
    }

    public int getPoints() {
        return switch (length) {
            case 1 -> 1;
            case 2 -> 2;
            case 3 -> 4;
            case 4 -> 7;
            case 5 -> 10;
            case 6 -> 15;
            case 7 -> 18;
            default -> length * 2;
        };
    }
}
