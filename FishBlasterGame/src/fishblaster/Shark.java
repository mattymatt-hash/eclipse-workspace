package fishblaster;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 24, 2025  
*/
import java.awt.Image;
import java.awt.Graphics;
import java.awt.Rectangle;
import javax.swing.ImageIcon;

public class Shark extends Fish  implements Scoring {
    private Image image;

    // Constants - size
    private static final int WIDTH = 60;
    private static final int HEIGHT = 30;

    // Construct with parameters
    public Shark(int x, int y, int speed, int pointValue) {
        super(x, y, speed, pointValue);
        image = new ImageIcon(getClass().getResource("/resources/images/shark.png")).getImage();
    }

    // Constructor with default point value
    public Shark(int x, int y, int speed) {
        this(x, y, speed, 50); // Delegate to main constructor
    }

    @Override
    public void move() {
        x -= speed; // swim left
    }

    @Override
    public void draw(Graphics g) {
        g.drawImage(image, x, y, WIDTH, HEIGHT, null); //  fixed size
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
