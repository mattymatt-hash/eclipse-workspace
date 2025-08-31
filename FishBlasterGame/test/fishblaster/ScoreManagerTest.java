package fishblaster;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 30, 2025  
*/
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ScoreManagerTest {
    private ScoreManager score;

    @BeforeEach
    public void setup() {
        score = new ScoreManager();
    }

    @Test
    public void testAddPoints() {
        score.addPoints(100);
        assertEquals(100, score.getScore());
    }

    @Test
    public void testReset() {
        score.addPoints(50);
        score.reset();
        assertEquals(0, score.getScore());
    }
}