package fishblaster;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 27, 2025  
*/

public class LivesManager {
    private int lives;

    public LivesManager(int startingLives) {
        this.lives = startingLives;
    }

    public int getLives() {
        return lives;
    }

    public void loseLife() {
        if (lives > 0) {
            lives--;
        }
    }

    public boolean isGameOver() {
        return lives <= 0;
    }

    // Resets lives custom
    public void reset(int startingLives) {
        this.lives = startingLives;
    }

    // Resets lives to default
    public void reset() {
        this.lives = 2;
    }
}