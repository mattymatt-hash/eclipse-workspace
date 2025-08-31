package fishblaster;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 27, 2025  
*/
import java.awt.Image;
import java.awt.Graphics;
import java.awt.Rectangle;
import javax.swing.ImageIcon;

public class Rainbowfish extends Fish  implements Scoring {
    private Image image;

    // Constants - size
    private static final int WIDTH = 50;
    private static final int HEIGHT = 25;

    // Constructor with parameters
    public Rainbowfish(int x, int y, int speed, int pointValue) {
        super(x, y, speed, pointValue);
        image = new ImageIcon(getClass().getResource("/resources/images/rainbowfish.png")).getImage();
    }

    // Constructor default point val
    public Rainbowfish(int x, int y, int speed) {
        this(x, y, speed, 30); 
    }

    @Override
    public void move() {
        x -= speed; // swims left
    }

    @Override
    public void draw(Graphics g) {
        g.drawImage(image, x, y, WIDTH, HEIGHT, null); // fixed size
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(x, y, WIDTH, HEIGHT); // same size used in draw
    }
    @Override
    public int getScoreValue() {
        return getPoints();
    }
}