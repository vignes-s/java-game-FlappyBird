import java.awt.*;
import javax.swing.*;

public class Pipe {
    private int x, y;
    private int width, height;
    private int speed;
    private boolean isTop;   // true for top pipe, false for bottom pipe
    private boolean passed;  // for scoring

    // Constructor for bottom pipe by default
    public Pipe(int x, int y, int height) {
        this(x, y, height, false);
    }

    // Constructor with isTop flag
    public Pipe(int x, int y, int height, boolean isTop) {
        this.x = x;
        this.y = y;
        this.width = 60;     // pipe width
        this.height = height;
        this.speed = 2;      // pipe speed
        this.isTop = isTop;
        this.passed = false;
    }

    // Move pipe to the left
    public void update() {
        x -= speed;
    }

    // Draw pipe as a simple green rectangle
    public void draw(Graphics g) {
        // Main pipe body
        g.setColor(Color.GREEN);
        g.fillRect(x, y, width, height);
        
        // Pipe border
        g.setColor(Color.DARK_GRAY);
        g.drawRect(x, y, width, height);
        
        // Add some simple details
        g.setColor(Color.GREEN.darker());
        g.fillRect(x + 5, y, 10, height);
        g.fillRect(x + width - 15, y, 10, height);
        
        // Pipe cap (wider part at the end)
        if (isTop) {
            // Cap at bottom of top pipe
            g.setColor(Color.GREEN);
            g.fillRect(x - 5, y + height - 20, width + 10, 20);
            g.setColor(Color.DARK_GRAY);
            g.drawRect(x - 5, y + height - 20, width + 10, 20);
        } else {
            // Cap at top of bottom pipe
            g.setColor(Color.GREEN);
            g.fillRect(x - 5, y, width + 10, 20);
            g.setColor(Color.DARK_GRAY);
            g.drawRect(x - 5, y, width + 10, 20);
        }
    }

    // Hitbox for collision
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    // Check if pipe is off screen
    public boolean isOffScreen() {
        return x + width < 0;
    }

    // Getters and setters
    public int getX() {
        return x;
    }

    public int getWidth() {
        return width;
    }

    public boolean isTop() {
        return isTop;
    }

    public boolean isPassed() {
        return passed;
    }

    public void setPassed(boolean passed) {
        this.passed = passed;
    }
}