import java.util.*;

public class GameState {
    public final List<Route> routes;
    public final Player[] players;
    public int currentPlayerIndex;
    public final List<TrainCard> deck;
    public Route selectedRoute;
    public boolean gameOver;

    public GameState(float[][][][] bluePaths, float[][][][] greenPaths,
                     float[][][][] purplePaths, float[][][][] redPaths) {
        routes = new ArrayList<>();
        int id = 0;
        for (float[][][] p : bluePaths)   routes.add(new Route(id++, p, TrainCard.BLUE));
        for (float[][][] p : greenPaths)  routes.add(new Route(id++, p, TrainCard.GREEN));
        for (float[][][] p : purplePaths) routes.add(new Route(id++, p, TrainCard.PURPLE));
        for (float[][][] p : redPaths)    routes.add(new Route(id++, p, TrainCard.RED));

        players = new Player[]{
            new Player("Player 1", TTRColor.BLUE),
            new Player("Player 2", TTRColor.GREEN),
            new Player("Player 3", TTRColor.PURPLE),
            new Player("Player 4", TTRColor.RED),
        };

        deck = buildDeck();
        Collections.shuffle(deck);
        for (Player p : players)
            for (int i = 0; i < 4; i++)
                p.addCard(drawFromDeck());

        currentPlayerIndex = 0;
        selectedRoute = null;
        gameOver = false;
    }

    private List<TrainCard> buildDeck() {
        List<TrainCard> d = new ArrayList<>();
        for (TrainCard tc : TrainCard.values()) {
            int count = (tc == TrainCard.WILD) ? 14 : 12;
            for (int i = 0; i < count; i++) d.add(tc);
        }
        return d;
    }

    public TrainCard drawFromDeck() {
        if (deck.isEmpty()) {
            deck.addAll(buildDeck());
            Collections.shuffle(deck);
        }
        return deck.remove(deck.size() - 1);
    }

    public Player currentPlayer() {
        return players[currentPlayerIndex];
    }

    public void drawCards(int count) {
        Player p = currentPlayer();
        for (int i = 0; i < count; i++) p.addCard(drawFromDeck());
        endTurn();
    }

    public boolean claimSelected() {
        if (selectedRoute == null) return false;
        if (!currentPlayer().claimRoute(selectedRoute)) return false;
        if (routes.stream().allMatch(r -> r.owner != null)) gameOver = true;
        endTurn();
        return true;
    }

    private void endTurn() {
        selectedRoute = null;
        currentPlayerIndex = (currentPlayerIndex + 1) % players.length;
    }

    public Player getWinner() {
        return Arrays.stream(players)
            .max(Comparator.comparingInt(p -> p.score))
            .orElse(null);
    }
}
