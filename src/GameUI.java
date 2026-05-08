import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.EnumMap;
import java.util.Map;

public class GameUI extends GameObject implements MouseListener {
    private final GameState state;
    private final Map<TrainCard, BufferedImage> cardImages = new EnumMap<>(TrainCard.class);

    private static final int PX     = 705;
    private static final int PW     = 390;
    private static final int CARD_W = 62;
    private static final int CARD_H = 85;

    // Updated each frame in paint() so click detection stays in sync with layout.
    private final Rectangle DRAW_BTN  = new Rectangle();
    private final Rectangle CLAIM_BTN = new Rectangle();

    public GameUI(GameState state) {
        super(PX, 0);
        this.state = state;
        for (TrainCard tc : TrainCard.values()) {
            try {
                cardImages.put(tc, ImageIO.read(new File(tc.getImagePath())));
            } catch (IOException ignored) {
                cardImages.put(tc, null);
            }
        }
    }

    @Override
    public void paint(Graphics2D g) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g.setColor(new Color(25, 25, 35, 230));
        g.fillRect(PX, 0, PW, 800);

        if (state.gameOver) {
            paintGameOver(g);
            return;
        }

        Player cur = state.currentPlayer();

        // ── Current player banner ──────────────────────────────────────────
        g.setColor(cur.getJavaColor());
        g.fillRect(PX, 0, PW, 50);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString(cur.name + "'s Turn", PX + 12, 33);

        // ── Player score list ──────────────────────────────────────────────
        int y = 58;
        for (Player p : state.players) {
            boolean active = (p == cur);
            g.setColor(active ? p.getJavaColor() : p.getJavaColor().darker().darker());
            g.fillRoundRect(PX + 5, y, PW - 10, 40, 8, 8);
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 13));
            g.drawString(p.name, PX + 12, y + 14);
            g.setFont(new Font("Arial", Font.PLAIN, 12));
            g.drawString("Score: " + p.score + "   Cards: " + p.totalCards(), PX + 12, y + 30);
            y += 44;
        }

        // ── Hand (2 rows: 3 cards then 2 cards) ───────────────────────────
        y += 8;
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Your Hand:", PX + 10, y);
        y += 6;

        TrainCard[] cards = TrainCard.values();
        int cx = PX + 10;
        for (int i = 0; i < 3; i++) {
            paintHandCard(g, cards[i], cur.hand.get(cards[i]), cx, y);
            cx += CARD_W + 6;
        }
        y += CARD_H + 5;
        cx = PX + 10;
        for (int i = 3; i < cards.length; i++) {
            paintHandCard(g, cards[i], cur.hand.get(cards[i]), cx, y);
            cx += CARD_W + 6;
        }
        y += CARD_H + 16;

        // ── Selected route info ────────────────────────────────────────────
        if (state.selectedRoute != null) {
            Route r = state.selectedRoute;
            g.setColor(new Color(255, 220, 0, 210));
            g.fillRoundRect(PX + 5, y, PW - 10, 80, 8, 8);
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 14));
            g.drawString("Selected Route", PX + 12, y + 18);
            g.setFont(new Font("Arial", Font.PLAIN, 13));
            g.drawString("Color:  " + r.requiredCard.name(), PX + 12, y + 36);
            g.drawString("Length: " + r.length + " cars", PX + 12, y + 52);
            g.drawString("Worth:  " + r.getPoints() + " points", PX + 12, y + 68);
        } else {
            g.setColor(new Color(70, 70, 90));
            g.fillRoundRect(PX + 5, y, PW - 10, 80, 8, 8);
            g.setColor(new Color(150, 150, 170));
            g.setFont(new Font("Arial", Font.ITALIC, 13));
            g.drawString("Click a route on the map", PX + 12, y + 35);
            g.drawString("to select it.", PX + 12, y + 53);
        }
        y += 90;

        // ── Action buttons ────────────────────────────────────────────────
        DRAW_BTN.setBounds(PX + 10, y, 190, 42);
        CLAIM_BTN.setBounds(PX + 10, y + 50, 190, 42);

        paintButton(g, DRAW_BTN, "Draw 2 Cards", new Color(50, 120, 200), true);
        boolean canClaim = state.selectedRoute != null && cur.canClaim(state.selectedRoute);
        paintButton(g, CLAIM_BTN, "Claim Route", new Color(50, 170, 70), canClaim);
        y += 100;

        // ── Instructions ──────────────────────────────────────────────────
        y += 10;
        g.setColor(new Color(130, 130, 155));
        g.setFont(new Font("Arial", Font.ITALIC, 12));
        g.drawString("Each turn: draw 2 cards OR", PX + 10, y);
        g.drawString("select a route and claim it.", PX + 10, y + 16);
        y += 36;

        // ── Longest continuous path ───────────────────────────────────────
        paintLongestPath(g, y + 16);
    }

    private void paintLongestPath(Graphics2D g, int y) {
        int[] lengths = new int[state.players.length];
        int maxLen = 0;
        for (int i = 0; i < state.players.length; i++) {
            lengths[i] = LongestPath.calculate(state.players[i], state.routes);
            if (lengths[i] > maxLen) maxLen = lengths[i];
        }

        g.setColor(new Color(200, 200, 220));
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Longest Continuous Path:", PX + 10, y);
        y += 20;

        for (int i = 0; i < state.players.length; i++) {
            Player p = state.players[i];
            boolean leader = maxLen > 0 && lengths[i] == maxLen;
            g.setColor(leader ? p.getJavaColor() : new Color(130, 130, 155));
            g.setFont(new Font("Arial", leader ? Font.BOLD : Font.PLAIN, 13));
            g.drawString(p.name + ": " + lengths[i] + (leader ? "  ★" : ""), PX + 12, y);
            y += 19;
        }
    }

    private void paintHandCard(Graphics2D g, TrainCard tc, int count, int x, int y) {
        BufferedImage img = cardImages.get(tc);
        if (img != null) {
            g.drawImage(img, x, y, CARD_W, CARD_H, null);
        } else {
            g.setColor(tc.getDisplayColor());
            g.fillRoundRect(x, y, CARD_W, CARD_H, 6, 6);
        }
        g.setColor(new Color(0, 0, 0, 170));
        g.fillOval(x + CARD_W - 19, y + CARD_H - 19, 19, 19);
        g.setColor(count > 0 ? Color.WHITE : new Color(140, 140, 140));
        g.setFont(new Font("Arial", Font.BOLD, 11));
        g.drawString(String.valueOf(count), x + CARD_W - 13, y + CARD_H - 5);
    }

    private void paintButton(Graphics2D g, Rectangle r, String label, Color color, boolean enabled) {
        g.setColor(enabled ? color : new Color(55, 55, 70));
        g.fillRoundRect(r.x, r.y, r.width, r.height, 10, 10);
        g.setColor(enabled ? Color.WHITE : new Color(90, 90, 105));
        g.setFont(new Font("Arial", Font.BOLD, 14));
        FontMetrics fm = g.getFontMetrics();
        int tx = r.x + (r.width - fm.stringWidth(label)) / 2;
        int ty = r.y + (r.height + fm.getAscent() - fm.getDescent()) / 2;
        g.drawString(label, tx, ty);
    }

    private void paintGameOver(Graphics2D g) {
        g.setColor(new Color(255, 215, 0));
        g.setFont(new Font("Arial", Font.BOLD, 28));
        g.drawString("Game Over!", PX + 65, 80);

        Player winner = state.getWinner();
        if (winner != null) {
            g.setColor(winner.getJavaColor());
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString(winner.name + " wins!", PX + 80, 120);
        }

        int y = 165;
        for (Player p : state.players) {
            g.setColor(p.getJavaColor());
            g.setFont(new Font("Arial", Font.BOLD, 16));
            g.drawString(p.name + ": " + p.score + " pts", PX + 30, y);
            y += 32;
        }
    }

    @Override
    public void update(float dt) {}

    @Override
    public void mouseClicked(MouseEvent e) {
        if (state.gameOver) return;
        int mx = e.getX(), my = e.getY();
        if (DRAW_BTN.contains(mx, my)) {
            state.drawCards(2);
        } else if (CLAIM_BTN.contains(mx, my)) {
            state.claimSelected();
        }
    }

    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
}
