package fishblaster;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 24, 2025  
*/
public class ScoreManager {
    private int score;

    public ScoreManager() {
        score = 0;
    }

    public void addPoints(int points) {
        score += points;
    }

    public int getScore() {
        return score;
    }
    
    public void reset() {
        score = 0;
    }
}