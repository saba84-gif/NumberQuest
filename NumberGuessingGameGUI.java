/*
 * ============================================================
 *  NUMBER QUEST | ARCADE EDITION
 *  Course   : Data Structures and Algorithms (DSA) - Lab Project
 *  Class    : BS-INIS-3A
 *  Teacher  : Mr. Huzaifa Maqbool
 *
 *  Developed by:
 *    Saba Bashir      (INFT251103015)
 *    Manahil Fatima   (INFT251103033)
 *    Fatima Kamran    (INFT251103051)
 *
 *  Signature: [YOUR FULL NAME]  |  Roll No: [YOUR ROLL NO]
 *  GitHub   : https://github.com/[YOUR-USERNAME]
 * ============================================================
 */

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.util.*;

public class NumberGuessingGameGUI extends JFrame {

    // THEME
    static final Color BG = new Color(10, 9, 27);
    static final Color PANEL = new Color(24, 21, 49);
    static final Color PURPLE = new Color(151, 71, 255);
    static final Color CYAN = new Color(0, 224, 255);
    static final Color PINK = new Color(255, 65, 170);
    static final Color WHITE = new Color(245, 245, 255);
    static final Color MUTED = new Color(165, 164, 190);
    static final Color GREEN = new Color(66, 230, 160);

    CardLayout layout = new CardLayout();
    JPanel pages = new JPanel(layout);

    // DSA: LINKED LIST
    static class Player {
        String name;
        int score;
        Player next;

        Player(String n, int s) {
            name = n;
            score = s;
        }
    }

    Player head;

    void addPlayer(String name, int score) {
        Player p = new Player(name, score);

        if (head == null) {
            head = p;
        } else {
            Player t = head;
            while (t.next != null) t = t.next;
            t.next = p;
        }
    }

    void sortPlayers() {
        if (head == null) return;

        boolean changed;
        do {
            changed = false;
            Player p = head;

            while (p.next != null) {
                if (p.score < p.next.score) {
                    String n = p.name;
                    int s = p.score;

                    p.name = p.next.name;
                    p.score = p.next.score;
                    p.next.name = n;
                    p.next.score = s;

                    changed = true;
                }
                p = p.next;
            }
        } while (changed);
    }

    // DSA: STACK
    Stack<Integer> history = new Stack<>();

    // DSA: QUEUE
    Queue<String> queue = new LinkedList<>();

    // GAME VARIABLES
    String playerName = "";
    int secret, max, remaining, low, high;
    int totalGames, totalWins;
    boolean multiplayer = false;
    boolean finished = false;

    JLabel hint, range, attempts, historyCount;
    JTextField guessInput;
    GlowButton guessBtn, undoBtn;

    public NumberGuessingGameGUI() {

        setTitle("NUMBER QUEST | ARCADE EDITION");
        setSize(1100, 740);
        setMinimumSize(new Dimension(850, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        pages.add(createHome(), "HOME");
        pages.add(createGame(), "GAME");

        setContentPane(pages);
        layout.show(pages, "HOME");
    }

    // ================= BACKGROUND =================

    class NeonBackground extends JPanel {
        java.util.List<Point> particles = new ArrayList<>();
        javax.swing.Timer timer;

        NeonBackground() {
            setOpaque(true);

            Random r = new Random();

            for (int i = 0; i < 35; i++) {
                particles.add(new Point(
                    r.nextInt(1200),
                    r.nextInt(800)
                ));
            }

            timer = new javax.swing.Timer(45, e -> {
                for (Point p : particles) {
                    p.y -= 1;
                    if (p.y < 0) {
                        p.y = getHeight();
                        p.x = new Random().nextInt(
                            Math.max(1, getWidth()));
                    }
                }
                repaint();
            });

            timer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            GradientPaint gradient = new GradientPaint(
                0, 0, new Color(10, 8, 30),
                getWidth(), getHeight(),
                new Color(31, 10, 58)
            );

            g2.setPaint(gradient);
            g2.fillRect(0, 0, getWidth(), getHeight());

            // Decorative glowing circles
            g2.setColor(new Color(130, 45, 255, 30));
            g2.fillOval(-120, -130, 430, 430);

            g2.setColor(new Color(0, 190, 255, 25));
            g2.fillOval(getWidth() - 300, 250, 430, 430);

            // Floating particles
            for (Point p : particles) {
                g2.setColor(new Color(120, 180, 255, 100));
                g2.fillOval(p.x, p.y, 3, 3);
            }

            g2.dispose();
        }
    }

    // ================= CUSTOM BUTTON =================

    class GlowButton extends JButton {

        Color first, second;
        boolean hover = false;

        GlowButton(String text, Color a, Color b) {
            super(text);
            first = a;
            second = b;

            setFont(new Font("SansSerif", Font.BOLD, 15));
            setForeground(WHITE);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    hover = true;
                    repaint();
                }

                public void mouseExited(MouseEvent e) {
                    hover = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            int w = getWidth();
            int h = getHeight();

            if (hover) {
                g2.setColor(new Color(
                    first.getRed(), first.getGreen(),
                    first.getBlue(), 65));
                g2.fillRoundRect(0, 0, w, h, 25, 25);
            }

            GradientPaint gp = new GradientPaint(
                0, 0, hover ? second : first,
                w, h, hover ? first : second
            );

            g2.setPaint(gp);
            g2.fillRoundRect(3, 3, w - 6, h - 6, 20, 20);

            g2.setColor(new Color(255, 255, 255, 35));
            g2.drawRoundRect(3, 3, w - 6, h - 6, 20, 20);

            FontMetrics fm = g2.getFontMetrics(getFont());

            g2.setFont(getFont());
            g2.setColor(WHITE);

            String text = getText();

            int x = (w - fm.stringWidth(text)) / 2;
            int y = (h - fm.getHeight()) / 2
                    + fm.getAscent();

            g2.drawString(text, x, y);
            g2.dispose();
        }
    }

    // ================= GLASS CARD =================

    class GlassCard extends JPanel {

        GlassCard() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(new Color(35, 30, 68, 220));
            g2.fillRoundRect(
                0, 0, getWidth(), getHeight(), 28, 28);

            g2.setColor(new Color(150, 120, 255, 75));
            g2.setStroke(new BasicStroke(1.2f));
            g2.drawRoundRect(
                0, 0, getWidth() - 1,
                getHeight() - 1, 28, 28);

            g2.dispose();
            super.paintComponent(g);
        }
    }

    // ================= HOME SCREEN =================

    JPanel createHome() {

        NeonBackground bg = new NeonBackground();
        bg.setLayout(new BorderLayout(25, 20));
        bg.setBorder(new EmptyBorder(25, 55, 25, 55));

        // TOP BAR
        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        JLabel logo = new JLabel("✦  N U M B E R   Q U E S T");
        logo.setFont(new Font("SansSerif", Font.BOLD, 19));
        logo.setForeground(CYAN);

        JLabel edition = new JLabel("ARCADE EDITION  •  JAVA");
        edition.setFont(new Font("SansSerif", Font.BOLD, 11));
        edition.setForeground(MUTED);

        top.add(logo, BorderLayout.WEST);
        top.add(edition, BorderLayout.EAST);

        bg.add(top, BorderLayout.NORTH);

        // CENTER HERO
        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        JLabel tag = new JLabel("✦  THE ULTIMATE NUMBER CHALLENGE");
        tag.setFont(new Font("SansSerif", Font.BOLD, 12));
        tag.setForeground(CYAN);
        tag.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("GUESS THE");
        title.setFont(new Font("SansSerif", Font.BOLD, 64));
        title.setForeground(WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title2 = new JLabel("UNKNOWN.");
        title2.setFont(new Font("SansSerif", Font.BOLD, 68));
        title2.setForeground(PURPLE);
        title2.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel description = new JLabel(
            "Think fast. Trust your instincts. Beat the challenge."
        );
        description.setFont(new Font("SansSerif", Font.PLAIN, 15));
        description.setForeground(MUTED);
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        GlowButton play = new GlowButton(
            "▶   PLAY NOW",
            new Color(130, 55, 255),
            new Color(0, 165, 235)
        );

        play.setPreferredSize(new Dimension(230, 57));
        play.setMaximumSize(new Dimension(230, 57));
        play.setAlignmentX(Component.CENTER_ALIGNMENT);

        play.addActionListener(e -> {
            String name = askName();

            if (name != null) {
                multiplayer = false;
                startGame(name);
            }
        });

        center.add(Box.createVerticalGlue());
        center.add(tag);
        center.add(Box.createVerticalStrut(20));
        center.add(title);
        center.add(title2);
        center.add(Box.createVerticalStrut(15));
        center.add(description);
        center.add(Box.createVerticalStrut(32));
        center.add(play);
        center.add(Box.createVerticalGlue());

        bg.add(center, BorderLayout.CENTER);

        // BOTTOM MENU CARDS
        JPanel bottom = new JPanel(new GridLayout(1, 3, 18, 0));
        bottom.setOpaque(false);
        bottom.setPreferredSize(new Dimension(800, 105));

        bottom.add(menuCard(
            "👥", "MULTIPLAYER",
            "Challenge your friends",
            () -> multiplayerStart()
        ));

        bottom.add(menuCard(
            "🏆", "LEADERBOARD",
            "View top players",
            () -> showLeaderboard()
        ));

        bottom.add(menuCard(
            "📊", "STATISTICS",
            "Explore game performance",
            () -> showStats()
        ));

        bg.add(bottom, BorderLayout.SOUTH);

        return bg;
    }

    JPanel menuCard(String icon, String title,
                    String subtitle, Runnable action) {

        GlassCard card = new GlassCard();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(13, 15, 10, 15));

        JLabel i = new JLabel(icon);
        i.setFont(new Font("SansSerif", Font.PLAIN, 23));
        i.setForeground(CYAN);

        JLabel t = new JLabel(title);
        t.setFont(new Font("SansSerif", Font.BOLD, 14));
        t.setForeground(WHITE);

        JLabel s = new JLabel(subtitle);
        s.setFont(new Font("SansSerif", Font.PLAIN, 11));
        s.setForeground(MUTED);

        card.add(i);
        card.add(Box.createVerticalStrut(4));
        card.add(t);
        card.add(Box.createVerticalStrut(3));
        card.add(s);

        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        card.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                action.run();
            }
        });

        return card;
    }

    // ================= GAME SCREEN =================

    JPanel createGame() {

        NeonBackground bg = new NeonBackground();
        bg.setLayout(new BorderLayout(20, 20));
        bg.setBorder(new EmptyBorder(30, 60, 35, 60));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        JLabel heading = new JLabel("✦  NUMBER QUEST");
        heading.setFont(new Font("SansSerif", Font.BOLD, 22));
        heading.setForeground(CYAN);

        JButton home = new JButton("← MAIN MENU");
        home.setForeground(WHITE);
        home.setBackground(PANEL);
        home.setFocusPainted(false);
        home.addActionListener(e -> layout.show(pages, "HOME"));

        top.add(heading, BorderLayout.WEST);
        top.add(home, BorderLayout.EAST);

        bg.add(top, BorderLayout.NORTH);

        GlassCard gameCard = new GlassCard();
        gameCard.setLayout(new BoxLayout(gameCard, BoxLayout.Y_AXIS));
        gameCard.setBorder(new EmptyBorder(25, 35, 25, 35));

        JLabel welcome = text("READY FOR THE CHALLENGE?", 24, WHITE);
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel instruction = text(
            "Find the secret number using the hints.",
            13, MUTED
        );
        instruction.setAlignmentX(Component.CENTER_ALIGNMENT);

        range = text("1  —  100", 34, CYAN);
        range.setAlignmentX(Component.CENTER_ALIGNMENT);

        attempts = text("ATTEMPTS LEFT: 8", 15, PINK);
        attempts.setAlignmentX(Component.CENTER_ALIGNMENT);

        historyCount = text("GUESSES MADE: 0", 13, MUTED);
        historyCount.setAlignmentX(Component.CENTER_ALIGNMENT);

        guessInput = new JTextField();
        guessInput.setFont(new Font("SansSerif", Font.BOLD, 35));
        guessInput.setHorizontalAlignment(JTextField.CENTER);
        guessInput.setForeground(CYAN);
        guessInput.setBackground(new Color(14, 12, 34));
        guessInput.setCaretColor(WHITE);
        guessInput.setBorder(
            new CompoundBorder(
                new LineBorder(PURPLE, 2, true),
                new EmptyBorder(10, 10, 10, 10)
            )
        );
        guessInput.setMaximumSize(new Dimension(280, 65));

        hint = text("YOUR ADVENTURE STARTS HERE!", 15, GREEN);
        hint.setAlignmentX(Component.CENTER_ALIGNMENT);

        guessBtn = new GlowButton(
            "SUBMIT GUESS  →",
            PURPLE, new Color(0, 150, 230)
        );
        guessBtn.setMaximumSize(new Dimension(280, 52));

        undoBtn = new GlowButton(
            "↶  UNDO LAST GUESS",
            new Color(65, 55, 130),
            new Color(100, 70, 190)
        );
        undoBtn.setMaximumSize(new Dimension(280, 48));

        JButton historyBtn = new JButton("VIEW GUESS HISTORY");
        historyBtn.setForeground(CYAN);
        historyBtn.setBackground(PANEL);
        historyBtn.setFocusPainted(false);
        historyBtn.setMaximumSize(new Dimension(280, 42));

        JButton next = new JButton("NEXT PLAYER →");
        next.setForeground(WHITE);
        next.setBackground(new Color(15, 130, 100));
        next.setFocusPainted(false);
        next.setMaximumSize(new Dimension(280, 45));
        next.setVisible(false);

        guessBtn.addActionListener(e -> makeGuess());
        guessInput.addActionListener(e -> makeGuess());
        undoBtn.addActionListener(e -> undo());
        historyBtn.addActionListener(e -> showHistory());
        next.addActionListener(e -> nextPlayer());

        // Store next button for multiplayer
        nextButton = next;

        gameCard.add(welcome);
        gameCard.add(Box.createVerticalStrut(10));
        gameCard.add(instruction);
        gameCard.add(Box.createVerticalStrut(28));
        gameCard.add(range);
        gameCard.add(Box.createVerticalStrut(10));
        gameCard.add(attempts);
        gameCard.add(Box.createVerticalStrut(5));
        gameCard.add(historyCount);
        gameCard.add(Box.createVerticalStrut(24));
        gameCard.add(guessInput);
        gameCard.add(Box.createVerticalStrut(20));
        gameCard.add(hint);
        gameCard.add(Box.createVerticalStrut(22));
        gameCard.add(guessBtn);
        gameCard.add(Box.createVerticalStrut(12));
        gameCard.add(undoBtn);
        gameCard.add(Box.createVerticalStrut(10));
        gameCard.add(historyBtn);
        gameCard.add(Box.createVerticalStrut(10));
        gameCard.add(next);

        JPanel holder = new JPanel(new GridBagLayout());
        holder.setOpaque(false);
        holder.add(gameCard);

        bg.add(holder, BorderLayout.CENTER);

        return bg;
    }

    JButton nextButton;

    JLabel text(String s, int size, Color color) {
        JLabel l = new JLabel(s);
        l.setFont(new Font("SansSerif", Font.BOLD, size));
        l.setForeground(color);
        return l;
    }

    // ================= PLAYER =================

    String askName() {
        String s = JOptionPane.showInputDialog(
            this, "Enter your player name:",
            "PLAYER REGISTRATION",
            JOptionPane.QUESTION_MESSAGE
        );

        return s == null || s.trim().isEmpty()
            ? null : s.trim();
    }

    // ================= START GAME =================

    void startGame(String name) {

        String[] levels = {
            "EASY  |  1 - 50",
            "MEDIUM  |  1 - 100",
            "HARD  |  1 - 500"
        };

        String level = (String) JOptionPane.showInputDialog(
            this, "SELECT YOUR DIFFICULTY",
            "CHOOSE YOUR LEVEL",
            JOptionPane.QUESTION_MESSAGE,
            null, levels, levels[1]
        );

        if (level == null) return;

        if (level.startsWith("EASY")) {
            max = 50;
            remaining = 10;
        } else if (level.startsWith("MEDIUM")) {
            max = 100;
            remaining = 8;
        } else {
            max = 500;
            remaining = 12;
        }

        playerName = name;
        secret = new Random().nextInt(max) + 1;

        low = 1;
        high = max;
        finished = false;

        history.clear();

        guessInput.setText("");
        guessInput.setEnabled(true);
        guessBtn.setEnabled(true);
        undoBtn.setEnabled(true);

        nextButton.setVisible(false);

        hint.setText("YOUR ADVENTURE STARTS HERE!");
        hint.setForeground(GREEN);

        updateDisplay();

        layout.show(pages, "GAME");
        guessInput.requestFocusInWindow();
    }

    // ================= GUESS LOGIC =================

    void makeGuess() {

        if (finished) return;

        int guess;

        try {
            guess = Integer.parseInt(guessInput.getText().trim());
        } catch (Exception e) {
            message("Enter a valid number!");
            return;
        }

        if (guess < low || guess > high) {
            message("Choose a number between " + low + " and " + high);
            return;
        }

        history.push(guess);
        remaining--;

        guessInput.setText("");

        if (guess == secret) {

            int score = remaining * 10 + 50;
            addPlayer(playerName, score);

            totalGames++;
            totalWins++;

            hint.setText("✦ AMAZING! YOU CRACKED THE CODE! +" + score);
            hint.setForeground(GREEN);

            finish();
            return;
        }

        if (guess < secret) {
            low = guess + 1;
            hint.setText("↑ TOO LOW! THINK BIGGER!");
            hint.setForeground(CYAN);
        } else {
            high = guess - 1;
            hint.setText("↓ TOO HIGH! AIM LOWER!");
            hint.setForeground(PINK);
        }

        updateDisplay();

        if (remaining <= 0) {
            addPlayer(playerName, 0);
            totalGames++;

            hint.setText("GAME OVER! ANSWER: " + secret);
            hint.setForeground(PINK);

            finish();
        }
    }

    void finish() {
        finished = true;

        guessInput.setEnabled(false);
        guessBtn.setEnabled(false);
        undoBtn.setEnabled(false);

        nextButton.setVisible(multiplayer);
        updateDisplay();

        if (!multiplayer) {
            message(hint.getText());
        }
    }

    // ================= UNDO STACK =================

    void undo() {

        if (finished || history.isEmpty()) {
            message("No guess available to undo!");
            return;
        }

        int removed = history.pop();
        remaining++;

        low = 1;
        high = max;

        for (int g : history) {
            if (g < secret) low = Math.max(low, g + 1);
            if (g > secret) high = Math.min(high, g - 1);
        }

        hint.setText("LAST GUESS REMOVED: " + removed);
        hint.setForeground(CYAN);

        updateDisplay();
    }

    void showHistory() {
        if (history.isEmpty()) {
            message("No guesses made yet.");
            return;
        }

        StringBuilder s = new StringBuilder();

        for (int i = 0; i < history.size(); i++) {
            s.append(i + 1).append(". ")
             .append(history.get(i)).append("\n");
        }

        JOptionPane.showMessageDialog(
            this, s.toString(),
            "GUESS HISTORY",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    void updateDisplay() {
        range.setText(low + "  —  " + high);
        attempts.setText("ATTEMPTS LEFT: " + remaining);
        historyCount.setText(
            "GUESSES MADE: " + history.size()
        );
    }

    // ================= MULTIPLAYER QUEUE =================

    void multiplayerStart() {

        queue.clear();

        String input = JOptionPane.showInputDialog(
            this, "Enter number of players (2-10):"
        );

        if (input == null) return;

        int n;

        try {
            n = Integer.parseInt(input);
        } catch (Exception e) {
            message("Invalid number!");
            return;
        }

        if (n < 2 || n > 10) {
            message("Enter between 2 and 10 players.");
            return;
        }

        for (int i = 1; i <= n; i++) {
            String name = askName();

            if (name == null) {
                queue.clear();
                return;
            }

            queue.offer(name);
        }

        multiplayer = true;
        nextPlayer();
    }

    void nextPlayer() {

        if (queue.isEmpty()) {
            multiplayer = false;
            message("ALL PLAYERS HAVE FINISHED!");
            layout.show(pages, "HOME");
            return;
        }

        String name = queue.poll();
        startGame(name);
    }

    // ================= LEADERBOARD =================

    void showLeaderboard() {

        sortPlayers();

        String[] cols = {
            "RANK", "PLAYER", "BEST SCORE"
        };

        java.util.List<Object[]> rows = new ArrayList<>();

        Player p = head;
        int rank = 1;

        while (p != null && rank <= 5) {
            rows.add(new Object[]{
                rank++, p.name, p.score
            });
            p = p.next;
        }

        if (rows.isEmpty()) {
            message("No player scores yet!");
            return;
        }

        Object[][] data = rows.toArray(new Object[0][]);

        JTable table = new JTable(data, cols);
        table.setRowHeight(38);
        table.setFont(new Font("SansSerif", Font.BOLD, 14));
        table.setBackground(PANEL);
        table.setForeground(WHITE);
        table.setGridColor(PURPLE);

        table.getTableHeader().setBackground(
            new Color(75, 35, 130)
        );
        table.getTableHeader().setForeground(WHITE);

        JOptionPane.showMessageDialog(
            this, new JScrollPane(table),
            "✦ TOP PLAYERS",
            JOptionPane.PLAIN_MESSAGE
        );
    }

    // ================= STATISTICS =================

    void showStats() {

        int count = 0;
        Player p = head;

        while (p != null) {
            count++;
            p = p.next;
        }

        double rate = totalGames == 0
            ? 0 : totalWins * 100.0 / totalGames;

        String info =
            "TOTAL PLAYERS: " + count +
            "\n\nTOTAL GAMES: " + totalGames +
            "\n\nTOTAL WINS: " + totalWins +
            "\n\nTOTAL LOSSES: " + (totalGames - totalWins) +
            "\n\nWIN RATE: " + String.format("%.1f", rate) + "%";

        JOptionPane.showMessageDialog(
            this, info,
            "PLAYER STATISTICS",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    void message(String s) {
        JOptionPane.showMessageDialog(this, s);
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new NumberGuessingGameGUI().setVisible(true);
        });
    }
}
