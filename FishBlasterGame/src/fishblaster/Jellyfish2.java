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
import java.awt.Color;

public class Jellyfish2 extends Fish  implements Scoring {
    private Image imageNormal;
    private Image imageRed;
    private boolean fromLeft;
    private boolean isFalling;
    private boolean isRed;
    
    public Jellyfish2(int x, int y, int speed, boolean fromLeft) {
        super(x, y, speed, 20);
        this.fromLeft = fromLeft;
        this.isFalling = false;
        this.isRed = false;
       
        // Load both images
        imageNormal = new ImageIcon(getClass().getResource("/resources/images/jellyfish2.png")).getImage();
        imageRed = new ImageIcon(getClass().getResource("/resources/images/redjellyfish.png")).getImage();
    }
    public boolean isFalling() {
        return isFalling;
    }

    public boolean isRed() {
        return isRed;
    }
    
    @Override
    public void move() {
        // Random activate falling 
        if (!isFalling && Math.random() < 0.01) {  // ~1% chance each frame
            isFalling = true;
            isRed = true;
        }

        if (isFalling) {
            y += speed + 2;
            // Wiggle as it falls
            x += Math.sin(System.currentTimeMillis() / 100.0) * 2;
        } else {
            x += fromLeft ? speed : -speed;

            // Small vertical wiggle 
            if ((x % 60) < 10) {
                y -= 5;
            }
        }
    }

    @Override
    public void draw(Graphics g) {
        Image currentImage = isRed ? imageRed : imageNormal;
        g.drawImage(currentImage, x, y, 30, 30, null);
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(x, y, 30, 30);
    }
    @Override
    public int getScoreValue() {
        return getPoints(); 
    }
}