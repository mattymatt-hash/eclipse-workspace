package fishblaster;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 24, 2025  
*/
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.Image;
import javax.swing.ImageIcon;

public class Goldfish extends Fish  implements Scoring {
    private Image image;

    // Constructor with custom point value
    public Goldfish(int x, int y, int speed, int pointValue) {
        super(x, y, speed, pointValue);
        image = new ImageIcon(getClass().getResource("/resources/images/goldfish.png")).getImage();
    }

    // Constructor with default point value
    public Goldfish(int x, int y, int speed) {
        this(x, y, speed, 10);
    }

    @Override
    public void move() {
        x += speed; // Goldfish swim to right
    }

    @Override
    public void draw(Graphics g) {
        g.drawImage(image, x, y, 39, 29, null);
    }

    @Override
    public Rectangle getBounds() {
    	  return new Rectangle(x, y, 35, 20); 
    }
    @Override
    public int getScoreValue() {
        return getPoints();  
    }
}