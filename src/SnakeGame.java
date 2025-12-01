import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.Timer;

public class SnakeGame extends JPanel implements ActionListener, KeyListener {

    // Window size and grid
    static final int WIDTH = 600;
    static final int HEIGHT = 600;
    final int tileSize = 25;
    final int cols = WIDTH / tileSize;
    final int rows = HEIGHT / tileSize;

    // Game state
    java.util.List<Point> snake = new ArrayList<>();
    Point food;
    Random rand = new Random();
    Timer timer;
    int dirX = 0, dirY = 0; 
    boolean gameOver = false;
    int score = 0;

    public SnakeGame() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        initGame();
        timer = new javax.swing.Timer(200, this);
        timer.start();
    }
   //test
    // Initialize or restart the game
    void initGame() {
        snake.clear();

        // start with 3 blocks
        snake.add(new Point(cols / 2, rows / 2));
        snake.add(new Point(cols / 2 - 1, rows / 2));
        snake.add(new Point(cols / 2 - 2, rows / 2));
        dirX = 0;
        dirY = 0;
        score = 0;
        gameOver = false;
        placeFood();
    }

    // Somewhere food
    void placeFood() {
        while (true) {
            int x = rand.nextInt(cols);
            int y = rand.nextInt(rows);
            Point p = new Point(x, y);
            if (!snake.contains(p)) {
                food = p;
                break;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Food
        g.setColor(Color.RED);
        g.fillRect(food.x * tileSize, food.y * tileSize, tileSize, tileSize);

        // Snake
        for (int i = 0; i < snake.size(); i++) {
            Point p = snake.get(i);
            if (i == 0) g.setColor(Color.GREEN);
            else g.setColor(new Color(34, 139, 34));
            g.fillRect(p.x * tileSize, p.y * tileSize, tileSize, tileSize);
        }

        // Score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Score: " + score, 10, 20);

        // Game over message
        if (gameOver) {
            String msg = "GAME OVER - Press R to Restart";
            g.setFont(new Font("Arial", Font.BOLD, 28));
            FontMetrics fm = g.getFontMetrics();
            int w = fm.stringWidth(msg);
            g.setColor(Color.WHITE);
            g.drawString(msg, (WIDTH - w) / 2, HEIGHT / 2);
        }
    }

    // Move the snake by direction
    void move() {
        if (gameOver) return;
        if (dirX == 0 && dirY == 0) return;

        Point head = snake.get(0);
        Point newHead = new Point(head.x + dirX, head.y + dirY);

        // Wall collision
        if (newHead.x < 0 || newHead.x >= cols || newHead.y < 0 || newHead.y >= rows) {
            gameOver = true;
            timer.stop();
            return;
        }

        // Self collision
        if (snake.contains(newHead)) {
            gameOver = true;
            timer.stop();
            return;
        }

        // head
        snake.add(0, newHead);

        // food
        if (newHead.equals(food)) {
            score++;
            placeFood();
        } else {

            snake.remove(snake.size() - 1);
        }
    }

    // Timer
    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
    }

    // controls
    @Override
    public void keyPressed(KeyEvent e) {
        int k = e.getKeyCode();
        if (k == KeyEvent.VK_UP && dirY != 1) { dirX = 0; dirY = -1; }
        else if (k == KeyEvent.VK_DOWN && dirY != -1) { dirX = 0; dirY = 1; }
        else if (k == KeyEvent.VK_LEFT && dirX != 1) { dirX = -1; dirY = 0; }
        else if (k == KeyEvent.VK_RIGHT && dirX != -1) { dirX = 1; dirY = 0; }
        else if (k == KeyEvent.VK_R) {
            initGame();
            timer.start();
            requestFocusInWindow();
        }
    }
    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}

}
