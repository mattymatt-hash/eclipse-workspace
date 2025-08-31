package fishblaster;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 28, 2025  
*/
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import javax.swing.ImageIcon;

public class Boss {
    private int x, y;
    private int screenWidth, screenHeight;
    private Shooter shooter;
    private LivesManager livesManager;
    private GameEngine engine; 
    private Image image;

    private boolean active = false;
    private boolean attacking = false; // swimming down to hit player
    private int hitsTaken = 0;
    private int attackCount = 0; // attack cycles completed

    private int wiggleDirection = 1; // 1 = right, -1 = left
    private int wiggleSpeed = 4;
    private int wiggleRange = 100;
    private int wiggleStartX;

    private int speed = 4; // speed swimming downwards
    private int targetX;   // target x for attack swim (bottom left or right)

    private static final int WIDTH = 140;
    private static final int HEIGHT = 80;

    public Boss(int screenWidth, int screenHeight, Shooter shooter, LivesManager livesManager,  GameEngine engine) {
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.shooter = shooter;
        this.livesManager = livesManager;
        this.engine = engine; 
        image = new ImageIcon(getClass().getResource("/resources/images/Boss.png")).getImage();
        resetPosition();
    }

    public void activate() {
        active = true;
        attacking = false;
        hitsTaken = 0;
        attackCount = 0;
        resetPosition();
    }

    private void resetPosition() {
        // Start top center
        x = screenWidth / 2 - WIDTH / 2;
        y = 20;
        wiggleStartX = x;
        targetX = 0;
    }

    public void update() {
        if (!active) return;

        if (!attacking) {
            // Wiggling left and right
            x += wiggleDirection * wiggleSpeed;
            if (x > wiggleStartX + wiggleRange) {
                wiggleDirection = -1;
            } else if (x < wiggleStartX - wiggleRange) {
                wiggleDirection = 1;
            }
        } else {
            // Attack swim downwards
            if (y < screenHeight - HEIGHT - 50) {
                y += speed;

                // Move horizontally towards targetX gradually
                if (x < targetX) x += speed;
                else if (x > targetX) x -= speed;

                if (getBounds().intersects(shooter.getBounds())) {
                    livesManager.loseLife();

                    if (livesManager.isGameOver()) {
                        engine.gameOver(); //Calls GameEngine to end the game
                        return;
                    }

                    attacking = false;
                    hitsTaken = 0;
                    attackCount++;
                    if (attackCount >= 3) {
                        active = false;
                    } else {
                        resetPosition();
                    }
                }

            } else {
                // Missed player, retreat to top
                attacking = false;
                hitsTaken = 0;
                attackCount++;
                if (attackCount >= 3) {
                    active = false;
                } else {
                    resetPosition();
                }
            }
        }
    }

    public void draw(Graphics g) {
        if (!active) return;
        g.drawImage(image, x, y, WIDTH, HEIGHT, null);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, WIDTH, HEIGHT);
    }

    public void takeDamage() {
        if (!active) return;
        hitsTaken++;
        if (hitsTaken >= 3) {
            if (attackCount >= 3) {
                // Boss defeated 
                active = false;
            } else {
                // Start attack swim to shooter bottom left or right
                attacking = true;
                hitsTaken = 0;
                targetX = (attackCount % 2 == 0) ? 50 : screenWidth - WIDTH - 50;
            }
        }
    }

    public boolean isDefeated() {
        return !active && attackCount >= 3;
    }

    public boolean isActive() {
        return active;
    }
}
