package fishblaster;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 25, 2025  
*/
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GameEngineTest {

    private GameEngine engine;

    @BeforeEach
    public void setUp() {
        engine = new GameEngine(800, 600);
    }

    @Test
    public void testScoreIncreasesWhenFishIsHit() {
        GameEngine engine = new GameEngine(800, 600);

        //fish at (400, 500) and make stationary
        Fish testFish = new Goldfish(400, 500, 0, 10);  // 10 points
        engine.spawnFish(testFish);

        // Shoot toward fish position
        engine.shoot(400, 500);

        // Run update til score increase or limit 
        int maxFrames = 60;
        int frame = 0;
        while (engine.getScoreManager().getScore() == 0 && frame < maxFrames) {
            engine.updateGame();
            frame++;
        }

        // Assert
        assertEquals(10, engine.getScoreManager().getScore(), "Score increases when fish hit");
    }
}
