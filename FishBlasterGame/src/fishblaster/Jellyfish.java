package fishblaster;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 27, 2025  
*/
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import javax.swing.ImageIcon;

public class Jellyfish extends Fish implements Scoring {
    private Image image;
    private boolean movingHorizontally = true;
    private int moveCounter = 0;
    private boolean fromLeft;

    private static final int WIDTH = 40;
    private static final int HEIGHT = 40;

    public Jellyfish(int x, int y, int speed, boolean fromLeft) {
        super(x, y, speed, 20); // Set point value to 20 
        this.fromLeft = fromLeft;
        this.image = new ImageIcon(getClass().getResource("/resources/images/jellyfish.png")).getImage();
    }

    @Override
    public void move() {
        if (movingHorizontally) {
            if (fromLeft) {
                x += speed;
            } else {
                x -= speed;
            }
        } else {
            y -= speed; // Move up
        }

        moveCounter++;

        // Change direction every 30 frames
        if (moveCounter >= 30) {
            movingHorizontally = !movingHorizontally;
            moveCounter = 0;
        }
    }

    @Override
    public void draw(Graphics g) {
        g.drawImage(image, x, y, WIDTH, HEIGHT, null);
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(x, y, WIDTH, HEIGHT);
    }
    @Override
    public int getScoreValue() {
        return getPoints(); 
    }
}
