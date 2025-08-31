package fishblaster;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 24, 2025  
*/
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import javax.swing.ImageIcon;

public class Shooter {
    private int x;
    private int y;
    private int width;
    private int height;
    private int screenWidth;
    private int screenHeight;
    private Image image;
    
    public Shooter(int startX, int canvasHeight) {
        this.x = startX;
        this.y = canvasHeight - 50; // Positioned near bottom
        this.width = 30;
        this.height = 30;
        this.screenWidth = startX * 2;       
        this.screenHeight = canvasHeight;
       
        image = new ImageIcon(getClass().getResource("/resources/images/cannon.png")).getImage();
    }
    
    public void reset() {
        x = screenWidth / 2;
        y = screenHeight - height - 10;
        // reset any other relevant state
    }
    
    public void moveTo(int mouseX) {
        this.x = mouseX - width / 2;
    }

    public Bullet shoot(int targetX, int targetY) {
        return new Bullet(x + width / 2, y, targetX, targetY);
    }

    public void draw(Graphics g) {
        g.drawImage(image, x, y, width, height, null);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
    public int getWidth() {
        return width;
    }
    public int getHeight() {
        return height;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}
