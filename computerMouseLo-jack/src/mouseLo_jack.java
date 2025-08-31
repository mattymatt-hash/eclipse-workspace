
/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jun 7, 2025  
*/

// this is not my code but i have modified it a few times till it was so screwed up i deleted it and started over




import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.Timer;
import java.util.TimerTask;

import java.io.BufferedWriter;    // these 5 imports are for logging your cordinates. if logging them isnt necessary then there not needed
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class mouseLo_jack {

    // Class-level visibility tracker, so toggleHud() can access it if needed
    static JFrame hud;
    static JLabel coordLabel;
    static final boolean[] isVisible = { true };

    public static void main(String[] args) {
        int confirm = JOptionPane.showConfirmDialog(
            null,
            "Start Mouse Lo-Jack?",
            "Start HUD",
            JOptionPane.YES_NO_OPTION
        );

        System.out.println("Dialog response: " + confirm);

        if (confirm != JOptionPane.YES_OPTION) {
            System.exit(0);
        }

        // Create HUD window
        hud = new JFrame();
        coordLabel = new JLabel("X: 0, Y: 0");
        coordLabel.setFont(new Font("Consolas", Font.PLAIN, 16));
        hud.add(coordLabel);
        hud.setUndecorated(true);
        hud.setSize(150, 30);
        hud.setAlwaysOnTop(true);
        hud.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        hud.setLocation(20, 20);
        hud.setVisible(true);

        // Global key listener inside app
        KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(e -> {
            if (e.getID() == KeyEvent.KEY_PRESSED) {
                if (e.isControlDown()) {
                    if (e.getKeyCode() == KeyEvent.VK_H) {
                        toggleHud();
                    } else if (e.getKeyCode() == KeyEvent.VK_L) {
                        PointerInfo pointerInfo = MouseInfo.getPointerInfo();
                        if (pointerInfo != null) {
                            Point loc = pointerInfo.getLocation();
                            logCoordinates(loc);
                            System.out.println("Logged coordinates: " + loc.x + ", " + loc.y);
                        }
                    }
                }
            }
            return false;
        });

        // Coordinate tracker
        Timer timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            public void run() {
                PointerInfo pointerInfo = MouseInfo.getPointerInfo();
                if (pointerInfo != null && isVisible[0]) {
                    Point loc = pointerInfo.getLocation();
                    coordLabel.setText("X: " + loc.x + ", Y: " + loc.y);
                    hud.setLocation(loc.x + 15, loc.y + 15);
                }
            }
        }, 0, 50);
    }

    private static void toggleHud() {
        isVisible[0] = !isVisible[0];
        hud.setVisible(isVisible[0]);
    }

    private static void logCoordinates(Point loc) {
        String filename = "coordinates_log.txt";
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String line = timestamp + " - X: " + loc.x + ", Y: " + loc.y;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename, true))) {
            bw.write(line);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

