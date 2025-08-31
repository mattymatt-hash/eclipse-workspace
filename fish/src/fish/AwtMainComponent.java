package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JFrame;

import fish.MainSurface;
import fish.CannonManager;
import fish.GameInitManager;
import fish.LayoutManager;
import fish.GamePartInfo;

public class AwtMainComponent {
    public static void main(String[] args) throws Exception {
        Toolkit tool = Toolkit.getDefaultToolkit();
        Dimension d = tool.getScreenSize();
        JFrame frame = new JFrame();
        GamePartInfo.getGameInfo().setGame(true);
        GamePartInfo.getGamingInfo().setScreenWidth(900);
        GamingPartInfo.getGamingInfo().setScreenHeight(600);
        frame.setSize(GamingPartInfo.getGamingInfo().getScreenWidth(), GamingPartInfo.getGamingInfo().getScreenHeight());
        frame.setUndecorated(true);
//      frame.getRootPane().setWindowDecorationStyle(JRootPane.NONE);
//      frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        MainSurface pane = new MainSurface();
        GamePartInfo.getGamingInfo().setSurface(pane);
        frame.setContentPane(pane);
//      frame.setAlwaysOnTop(true);
        frame.setVisible(true);
        frame.addMouseListener(new MouseListener() {

            @Override
            public void mouseReleased(MouseEvent e) {
            }

            @Override
            public void mousePressed(MouseEvent e) {
                if (GameInitManager.getGameInitManager().isIniting()) {
                    return;
                }
                if (!LayoutManager.getLayoutManager().onClick(e.getX(), e.getY())) {
                    CannonManager.getCannonManager().shot(e.getX(), e.getY());
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
            }

            @Override
            public void mouseEntered(MouseEvent e) {
            }

            @Override
            public void mouseClicked(MouseEvent e) {
            }
        });
//      frame.pack();
        pane.action();

        new Thread(new Runnable() {
            public void run() {
                GameInitManager.getGameInitManager().init();
            }
        }).start();
    }
}

