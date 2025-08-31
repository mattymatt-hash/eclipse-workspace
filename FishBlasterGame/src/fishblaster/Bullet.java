package fishblaster;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 24, 2025  
*/
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Bullet {
    private double x, y;
    private double velX, velY;
    private final double speed = 10;

    public Bullet(int startX, int startY, int targetX, int targetY) {
        this.x = startX;
        this.y = startY;

        double dx = targetX - startX;
        double dy = targetY - startY;
        double length = Math.sqrt(dx * dx + dy * dy);

        // Normalize and scale velocity
        velX = (dx / length) * speed;
        velY = (dy / length) * speed;
    }

    public void move() {
        x += velX;
        y += velY;
    }

    public void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval((int) x - 3, (int) y - 3, 6, 6); 
    }

    public boolean collidesWith(Fish fish) {
        return this.getBounds().intersects(fish.getBounds());
    }

    public boolean isOffScreen(int screenHeight) {
        return y < 0 || y > screenHeight || x < 0 || x > 800; // when 800 is canvas width
    }

    public Rectangle getBounds() {
        return new Rectangle((int) x - 3, (int) y - 3, 6, 6); // Match shape drawing
    }

    public int getX() {
        return (int) x;
    }

    public int getY() {
        return (int) y;
    }
}