package fishblaster;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 24, 2025  
*/
import java.awt.Graphics;
import java.awt.Rectangle;

public abstract class Fish {
    protected int x, y;
    protected int speed;
    protected int pointValue;
    protected boolean alive;

    public Fish(int x, int y, int speed, int pointValue) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.pointValue = pointValue;
        this.alive = true;
    }

    public abstract void move();
    public abstract void draw(Graphics g);

    public int getPoints() {
        return pointValue;
    }

    public boolean isAlive() {
        return alive;
    }

    public boolean isOffScreen(int screenWidth, int screenHeight) {
        return x < -50 || x > screenWidth + 50 || y < -50 || y > screenHeight + 50;
    }
    
    public void kill() {
        this.alive = false;
    }

    public int getX() { return x; }
    public int getY() { return y; }

    public Rectangle getBounds() {
    return new Rectangle(x, y, 50, 30); // Adjust width & height to fit fish image
}
    public boolean collidesWith(Shooter shooter) {
        Rectangle fishBounds = this.getBounds();
        Rectangle shooterBounds = new Rectangle(shooter.getX(), shooter.getY(), 30, 30); // match cannon size
        return fishBounds.intersects(shooterBounds);
    }
}

