package fishblaster;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 24, 2025  
*/
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
/**
* Sets up main window initializes the GamePanel.
*/
public class FishBlasterGame {

	public static void main(String[] args) {
		// runs GUI code on the Event Dispatch Thread to avoid bugs n glitch etc
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Fish Blaster Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            GamePanel gamePanel = new GamePanel();
            frame.add(gamePanel);

            frame.pack();              // helps size game stuff at the correct sizes
            frame.setLocationRelativeTo(null);  // Centers game window
            frame.setVisible(true);    // Shows game screen
        });
    }
}
