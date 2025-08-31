package fishblaster;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 24, 2025  
*/
import java.awt.Graphics;
import java.util.ArrayList; 
import java.util.List; 
//import java.util.Iterator;
import java.awt.Color;
import java.awt.Font;
import java.util.concurrent.CopyOnWriteArrayList;

public class GameEngine implements Runnable {
   // private ArrayList<Fish> fishList;       changed to copyonwritearraylist after having problems with boss and lives and program throwing errors
  //  private ArrayList<Bullet>bullets;       changed to copyonwritearraylist after having problems with boss and lives and program throwing errors
	private Thread gameThread;  
	private CopyOnWriteArrayList<Fish> fishList;
	private CopyOnWriteArrayList<Bullet> bullets;
	private Shooter shooter;
    private ScoreManager scoreManager;
    private LivesManager livesManager;
    private Boss boss;
    private boolean bossActive = false;
    private boolean running;
    private boolean gameOver = false;
    private int width, height; // Screen size for bounds
    private int finalHighScore = 0;
   
    public GameEngine(int width, int height) {
        this.width = width;
        this.height = height;

       // fishList = new ArrayList<>();     changed to copyonwrite arraylist
      //  bullets = new ArrayList<>();      changed to copyonwrite arraylist
        fishList = new CopyOnWriteArrayList<>();
        bullets = new CopyOnWriteArrayList<>();
        shooter = new Shooter(width / 2, height);
        scoreManager = new ScoreManager();
        livesManager = new LivesManager(2);
        boss = new Boss(width, height, shooter, livesManager, this);
        running = false;
    }

    public void updateShooterPosition(int mouseX) {
        shooter.moveTo(mouseX);
    }

    public Shooter getShooter() {
        return shooter;
    }

    public LivesManager getLivesManager() {
        return livesManager;
    }
    
    public ScoreManager getScoreManager() {
        return scoreManager;
    }

    public void start() {
        if (gameThread == null || !gameThread.isAlive()) {
            running = true;
            gameThread = new Thread(this);
            gameThread.start();
        }
    }

    public void stop() {
        running = false;
    }

    @Override
    public void run() {
        while (running) {
            updateGame();
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void updateGame() {
        if (gameOver) return;

        if (!bossActive && scoreManager.getScore() >= 500) {
            bossActive = true;
            boss.activate();
            System.out.println("Boss activated!");
        }

        if (bossActive) {
            boss.update();

            if (boss.isDefeated()) {
                bossActive = false;
                triggerWin();
            }
        }

        moveFish();
        moveBullets();
        detectCollisions();
        checkFallingJellyfishCollisions();
        removeOffscreenEntities();
    }

    private void restartGame() {
        shooter.reset();             // make sure Shooter has a reset() method
        fishList.clear();            // clear enemies
        bullets.clear();             // clear bullets
        boss = new Boss(width, height, shooter, livesManager, this);
        livesManager.reset();        // reset lives
        scoreManager.reset();        // reset score
        gameOver = false;
        running = true;
        bossActive = false;
        gameOver = false;
        gameThread = new Thread(this);
        gameThread.start();          // start game loop again
    }
    
    private void moveFish() {
        for (Fish f : fishList) {
            f.move();
        }
    }

    private void moveBullets() {
        for (Bullet b : bullets) {
            b.move();
        }
    }

    private void detectCollisions() {
        List<Bullet> bulletsToRemove = new ArrayList<>();
        List<Fish> fishToRemove = new ArrayList<>();

        for (Bullet bullet : bullets) {
            // Boss collision
            if (bossActive && boss.getBounds().intersects(bullet.getBounds())) {
                bulletsToRemove.add(bullet);
                boss.takeDamage();
                continue;
            }

            for (Fish fish : fishList) {
                if (bullet.collidesWith(fish)) {
                    bulletsToRemove.add(bullet);
                    fishToRemove.add(fish);
                    scoreManager.addPoints(fish.getPoints());
                    break; // A bullet can hit only one fish
                }
            }
        }

        bullets.removeAll(bulletsToRemove);
        fishList.removeAll(fishToRemove);
    }
    private void checkFallingJellyfishCollisions() {
        List<Fish> jellyfishToRemove = new ArrayList<>();

        for (Fish fish : fishList) {
            if (fish instanceof Jellyfish2) {
                Jellyfish2 jelly = (Jellyfish2) fish;

                if (jelly.isFalling() && jelly.getBounds().intersects(shooter.getBounds())) {
                    livesManager.loseLife();
                    jellyfishToRemove.add(fish);

                    if (livesManager.isGameOver()) {
                        fishList.removeAll(jellyfishToRemove); // Clean up and return
                        gameOver();
                        return;
                    }
                }
            }
        }

        fishList.removeAll(jellyfishToRemove);
    }

    private void removeOffscreenEntities() {
        bullets.removeIf(b -> b.isOffScreen(height));
        fishList.removeIf(f -> f.isOffScreen(width, height));
    }

    public void shoot(int targetX, int targetY) {
        Bullet newBullet = shooter.shoot(targetX, targetY);
        bullets.add(newBullet);
    }

    public void draw(Graphics g) {
        for (Fish f : fishList) {
            f.draw(g);
        }

        for (Bullet b : bullets) {
            b.draw(g);
        }

        if (bossActive) {
            boss.draw(g);
        }

        shooter.draw(g);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString("Score: " + scoreManager.getScore(), 10, 20);
        g.drawString("Lives: " + livesManager.getLives(), 120, 20);

        if (gameOver) {
            g.setFont(new Font("Arial", Font.BOLD, 48));
            g.setColor(Color.RED);
            g.drawString("GAME OVER", width / 2 - 150, height / 2);
            g.drawString("High Score: " + finalHighScore, width / 2 - 150, height / 2 + 60);
        }
    }

    private void triggerWin() {
        running = false;
        System.out.println("You Win!");
        javax.swing.JOptionPane.showMessageDialog(null, "You defeated the boss! You win!");
        gameOver = true;
    }

    public void gameOver() {
        gameOver = true;
        running = false;
        System.out.println("Game Over!");
       
        String name = javax.swing.JOptionPane.showInputDialog(null, "Enter your initials (3 letters):");

        if (name == null || name.length() == 0) {
            name = "???";
        } else if (name.length() > 3) {
            name = name.substring(0, 3);
        }

        HighScores.saveScore(name, scoreManager.getScore());
        finalHighScore = HighScores.getHighScore();
        int choice = javax.swing.JOptionPane.showConfirmDialog(
                null,
                "Game Over!\nYour score: " + scoreManager.getScore() + "\nPlay again?",
                "Play Again?",
                javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (choice == javax.swing.JOptionPane.YES_OPTION) {
            restartGame();
        } else {
            System.exit(0); 
        }
    }

    public int getFishCount() {
        return fishList.size();
    }

    public void spawnFish(Fish fish) {
        fishList.add(fish);
    }

    public void addBullet(Bullet bullet) {
        bullets.add(bullet);
    }
}
