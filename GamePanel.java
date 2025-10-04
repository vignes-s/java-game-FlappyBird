import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener, KeyListener {

    private Bird bird;
    private ArrayList<Pipe> pipes;
    private Timer timer;
    private boolean gameOver = false;
    private int score = 0;

    private int pipeSpacing = 200; // distance between pipe pairs
    private int gap = 150;         // vertical gap between top and bottom pipe
    private Random random;

    // Constructor
    public GamePanel() {
        setFocusable(true);
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.cyan);

        bird = new Bird(100, 300);
        pipes = new ArrayList<>();
        random = new Random();

        addKeyListener(this);
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw bird
        bird.draw(g);
        
        // Draw pipes
        for (Pipe pipe : pipes) {
            pipe.draw(g);
        }

        // Draw score
        g.setColor(Color.black);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 30);

        // Game over message
        if (gameOver) {
            g.setColor(Color.red);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over", 250, 300);
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.drawString("Press SPACE to Restart", 270, 340);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            bird.update();

            // Check if bird hits ground or ceiling
            if (bird.getY() > getHeight() || bird.getY() < 0) {
                gameOver = true;
            }

            // Spawn new pipe pair if needed
            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < getWidth() - pipeSpacing) {
                addPipePair(getWidth());
            }

            ArrayList<Pipe> toRemove = new ArrayList<>();
            for (Pipe pipe : pipes) {
                pipe.update();

                // Collision check
                if (pipe.getBounds().intersects(bird.getBounds())) {
                    gameOver = true;
                }

                // Score counting only for bottom pipes that haven't been passed yet
                if (!pipe.isTop() && !pipe.isPassed() && pipe.getX() + pipe.getWidth() < bird.getX()) {
                    score++;
                    pipe.setPassed(true); // mark this pipe as counted
                }

                // Remove pipes that are off-screen
                if (pipe.getX() + pipe.getWidth() < 0) {
                    toRemove.add(pipe);
                }
            }
            pipes.removeAll(toRemove);
        }
        repaint();
    }

    // Spawn top-bottom pipe pair at given x position
    private void addPipePair(int x) {
        // Make sure we have valid screen height
        int screenHeight = getHeight();
        if (screenHeight <= 0) screenHeight = 600; // fallback
        
        // Calculate pipe heights with proper bounds
        int maxTopHeight = screenHeight - gap - 50; // leave some space
        int topHeight = 50 + random.nextInt(Math.max(1, maxTopHeight - 50));
        
        int bottomY = topHeight + gap;
        int bottomHeight = screenHeight - bottomY;

        // Only add pipes if they make sense
        if (topHeight > 0 && bottomHeight > 0 && bottomY < screenHeight) {
            Pipe topPipe = new Pipe(x, 0, topHeight, true);
            Pipe bottomPipe = new Pipe(x, bottomY, bottomHeight, false);

            pipes.add(topPipe);
            pipes.add(bottomPipe);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            if (gameOver) {
                // Restart the game
                bird = new Bird(100, 300);
                pipes.clear();
                score = 0;
                gameOver = false;
            } else {
                bird.jump();
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}
    
    @Override
    public void keyTyped(KeyEvent e) {}
}