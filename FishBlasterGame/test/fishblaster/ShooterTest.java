package fishblaster;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 30, 2025  
*/
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ShooterTest {
    private Shooter shooter;

    @BeforeEach
    public void setup() {
        shooter = new Shooter(400, 600);
    }

    @Test
    public void testInitialPosition() {
        assertEquals(400, shooter.getX());
    }

    @Test
    public void testMoveTo() {
        shooter.moveTo(250);
        assertEquals(250 - shooter.getWidth() / 2, shooter.getX());
    }


    @Test
    public void testShootCreatesBullet() {
        Bullet bullet = shooter.shoot(400, 300);
        assertNotNull(bullet);
        assertEquals(shooter.getX() + shooter.getWidth() / 2, bullet.getX());
    }
}
