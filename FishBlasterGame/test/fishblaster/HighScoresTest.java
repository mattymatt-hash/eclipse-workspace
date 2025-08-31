package fishblaster;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 28, 2025  
*/
import org.junit.jupiter.api.*;
import java.io.*;
import java.nio.file.*;

import static org.junit.jupiter.api.Assertions.*;

class HighScoresTest {

    private static final String FILE_NAME = "highscores.txt";

    @BeforeEach
    void setUp() throws IOException {
        Files.write(Paths.get(FILE_NAME), "".getBytes());
    }

    @AfterEach
    void tearDown() throws IOException {
        Files.deleteIfExists(Paths.get(FILE_NAME));
    }

    @Test
    void testSaveAndGetHighScore() {
        HighScores.saveScore("AAA", 50);
        HighScores.saveScore("BBB", 100);
        HighScores.saveScore("CCC", 75);

        int highScore = HighScores.getHighScore();
        assertEquals(100, highScore);
    }

    @Test
    void testEmptyFileReturnsZero() {
        int highScore = HighScores.getHighScore();
        assertEquals(0, highScore);
    }

    @Test
    void testInvalidLinesAreIgnored() throws IOException {
        Files.write(Paths.get(FILE_NAME), "abc\nXYZ:200\nBOB:-10\nzzz:xyz\n".getBytes());

        int highScore = HighScores.getHighScore();
        assertEquals(200, highScore);
    }
}
