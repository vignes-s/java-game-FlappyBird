import java.awt.*;
import javax.swing.*;

public class Bird {
    private int x, y;
    private int width, height;
    private int velocity;
    private int gravity;
    private int lift;

    public Bird(int x, int y) {
        this.x = x;
        this.y = y;
        this.width = 34;   // typical Flappy Bird size
        this.height = 24;
        this.velocity = 0;
        this.gravity = 1;   // fall speed
        this.lift = -12;    // jump strength
    }

    // Update position (gravity effect)
    public void update() {
        velocity += gravity;
        y += velocity;

        // Limit falling speed
        if (velocity > 15) {
            velocity = 15;
        }
    }

    // Bird jumps up
    public void jump() {
        velocity = lift;
    }

    // Draw bird as a simple yellow circle/oval
    public void draw(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(x, y, width, height);
        
        // Add a simple eye
        g.setColor(Color.BLACK);
        g.fillOval(x + width/2, y + height/3, 4, 4);
        
        // Add border
        g.setColor(Color.ORANGE);
        g.drawOval(x, y, width, height);
    }

    // Get hitbox for collisions
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    // Getters
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}