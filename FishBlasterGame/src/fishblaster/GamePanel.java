package fishblaster;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 24, 2025  
*/
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

@SuppressWarnings("serial")
public class GamePanel extends JPanel implements ActionListener, MouseMotionListener, MouseListener {
    private GameEngine gameEngine;
    private int mouseX = 400, mouseY = 300;
    private Timer spawnTimer; 
    private Timer jellyfishTimer;
    private boolean jellyfishSpedUp = false;
    private int jellyfishDelay = 4000;
    private String statusMessage = "";
    private long messageDisplayTime = 0;
   // private LivesManager livesManager;
   // private Shooter shooter;

    public GamePanel() {
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.CYAN);
        setFocusable(true);
        addMouseMotionListener(this);
        addMouseListener(this);
        
        gameEngine = new GameEngine(800, 600);
        gameEngine.start(); // ← THIS MUST BE CALLED

        spawnTimer = new Timer(2000, e -> spawnRandomFish());
        spawnTimer.start();

        // Game update + repaint timer
        new Timer(16, e -> {
            gameEngine.updateGame(); // happening in thread
            repaint();
            System.out.println("Fish count: " + gameEngine.getFishCount());
        }).start();

        // Jellyfish spawn
        jellyfishTimer = new Timer(jellyfishDelay, e -> spawnJellyfish());
        jellyfishTimer.start();

        gameEngine.getShooter();
        gameEngine.getLivesManager();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        gameEngine.draw(g);
        drawCrosshair(g);

        if (!statusMessage.isEmpty()) {
            long currentTime = System.currentTimeMillis();
            if (currentTime - messageDisplayTime < 3000) { // Show for 3 seconds
                g.setFont(new Font("Arial", Font.BOLD, 24));
                g.setColor(Color.MAGENTA);
                g.drawString(statusMessage, 250, 100);  // Center-ish position
            } else {
                statusMessage = "";  // Clear after 3 sec
            }
        }
    }

    private void spawnRandomFish() {
    	System.out.println("Attempting to spawn fish...");
    	int y = (int)(Math.random() * 400) + 50; // spawn somewhere vertically
        int speed = (int)(Math.random() * 3) + 1;

        Fish newFish;

        int type = (int)(Math.random() * 7);

        switch (type) {
            case 0:
                newFish = new Clownfish(0, y, speed);
                break;
            case 1:
                newFish = new Shark(800, y, speed);
                break;
            case 2:
                newFish = new Goldfish(0, y, speed);
                break;
            case 3:
                newFish = new Rainbowfish(800, y, speed);
                break;
            case 4:
                newFish = new Pufferfish(0, y, speed);
                break;
            case 5: {
                boolean fromLeft = Math.random() < 0.5;
                int jellyX = fromLeft ? 0 : 800;
                newFish = new Jellyfish(jellyX, y, speed, fromLeft);
                break;
            }   
            case 6: {
                boolean fromLeft = Math.random() < 0.5;
                int jellyX = fromLeft ? 0 : 800;
                newFish = new Jellyfish2(jellyX, y, speed, fromLeft);
                break;
            }
            default:
                newFish = new Goldfish(0, y, speed);
                break;
        }

        System.out.println("Spawning fish: " + newFish.getClass().getSimpleName());  // Temporary debug line
        gameEngine.spawnFish(newFish);
    }

    private void spawnJellyfish() {
        int y = (int)(Math.random() * 500) + 50;
        int speed = (int)(Math.random() * 3) + 1;
        boolean fromLeft = Math.random() < 0.5;
        int x = fromLeft ? 0 : 800;

        Fish jelly;
        if (Math.random() < 0.5) {
            jelly = new Jellyfish(x, y, speed, fromLeft);
        } else {
            jelly = new Jellyfish2(x, y, speed, fromLeft);
        }

        gameEngine.spawnFish(jelly);
        checkAndSpeedUpJellyfish();
    }

    private void checkAndSpeedUpJellyfish() {
        int currentScore = gameEngine.getScoreManager().getScore();
        if (currentScore >= 300 && !jellyfishSpedUp) {
            jellyfishDelay = 2000;  // Make them spawn faster
            jellyfishTimer.setDelay(jellyfishDelay);
            jellyfishSpedUp = true;
            System.out.println("Jellyfish are now spawning faster!");
        }
    }

    private void drawCrosshair(Graphics g) {
        g.setColor(Color.RED);
        int size = 20;
        g.drawLine(mouseX - size, mouseY, mouseX + size, mouseY);
        g.drawLine(mouseX, mouseY - size, mouseX, mouseY + size);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        gameEngine.updateGame();
        repaint();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        mouseX = e.getX();
        mouseY = e.getY();
        gameEngine.updateShooterPosition(mouseX);
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        mouseMoved(e);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        gameEngine.shoot(mouseX, mouseY);
    }

    // Unused mouse events
    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}
}
