package fishblaster;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 30, 2025  
*/
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LivesManagerTest {
    private LivesManager manager;

    @BeforeEach
    public void setup() {
        manager = new LivesManager(2);  // 2 lives 
    }

    @Test
    public void testInitialLives() {
        assertEquals(2, manager.getLives());
    }

    @Test
    public void testLoseLife() {
        manager.loseLife();
        assertEquals(1, manager.getLives());
    }

    @Test
    public void testLoseLifeDoesNotGoNegative() {
        manager.loseLife();
        manager.loseLife();
        manager.loseLife();  // Should not go below 0
        assertEquals(0, manager.getLives());
    }

    @Test
    public void testReset() {
        manager.loseLife();
        manager.reset();
        assertEquals(2, manager.getLives()); 
    }
}
