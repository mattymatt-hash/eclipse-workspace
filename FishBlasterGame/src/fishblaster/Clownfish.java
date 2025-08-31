package fishblaster;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 24, 2025  
*/
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.Image;
import javax.swing.ImageIcon;

public class Clownfish extends Fish implements Scoring {
    private Image image;

    // Constructor custom point value
    public Clownfish(int x, int y, int speed, int pointValue) {
        super(x, y, speed, pointValue);
        image = new ImageIcon(getClass().getResource("/resources/images/clownfish.png")).getImage();
    }

    // Constructor default point value 
    public Clownfish(int x, int y, int speed) {
        this(x, y, speed, 20); // Default 20 points
    }

    @Override
    public void move() {
        x += speed; // swims right
    }

    @Override
    public void draw(Graphics g) {
        g.drawImage(image, x, y, 40, 20, null); // draw image at fixed size
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(x, y, 40, 20); // Matches image draw size
    }
   
    @Override
    public int getScoreValue() {
        return getPoints(); // from Fish superclass
    }
}

