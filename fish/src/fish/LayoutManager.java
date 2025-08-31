package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
import java.util.ArrayList;

import Constant;
import GamingInfo;
import Bottom;
import BottomGold;
import BottomTime;
import ButtonAdapter;
import Cannon;
import DownCannonButtonListener;
import UpCannonButtonListener;
import Button;
import LogTools;
/**
 * Layout manager for the game UI components
 * Handles layout of buttons, cannon, and bottom UI elements
 * Singleton pattern used
 * 
 * Author: Xiloerfan
 */
public class LayoutManager {
    private static LayoutManager manager;

    /** All buttons in the layout */
    private ArrayList<LayoutInfo> allButton = new ArrayList<>();

    /** Bottom gold UI element, used by ScoreManager */
    private BottomGold bottomGold;

    /** Bottom time UI element, used by other components */
    private BottomTime bottomTime;

    /** Currently used cannon */
    private Cannon cannon;

    /**
     * Initialize the cannon and add it to the gaming surface
     */
    public void initCannon(Cannon cannon) {
        try {
            this.cannon = cannon;
            if (GamingInfo.getGamingInfo().getSurface() != null) {
                GamingInfo.getGamingInfo().getSurface().putDrawablePic(Constant.GUN_LAYER, cannon);
            }
        } catch (Exception e) {
            LogTools.doLogForException(e);
        }
    }

    /**
     * Animate and update the cannon with a scaling transition effect
     */
    public void updateCannon(final Cannon newCannon) {
        new Thread(() -> {
            try {
                float scale;
                float pos;
                // Shrinking effect on old cannon
                for (int i = 5; i >= 1; i--) {
                    scale = i * 0.2f;
                    pos = (5 - i) * 0.2f;
                    cannon.getPicMatrix().setTranslate(
                        cannon.getX() + cannon.getPicWidth() / 2 * pos,
                        cannon.getY() + cannon.getPicHeight() / 2 * pos);
                    cannon.getPicMatrix().preScale(scale, scale);
                    Thread.sleep(60);
                }
                // Remove old cannon
                GamingInfo.getGamingInfo().getSurface().removeDrawablePic(Constant.GUN_LAYER, cannon);

                // Set new cannon
                cannon = newCannon;
                GamingInfo.getGamingInfo().getSurface().putDrawablePic(Constant.GUN_LAYER, cannon);

                // Growing effect on new cannon
                for (int i = 1; i <= 5; i++) {
                    scale = i * 0.2f;
                    pos = (5 - i) * 0.2f;
                    cannon.getPicMatrix().setTranslate(
                        cannon.getX() + cannon.getPicWidth() / 2 * pos,
                        cannon.getY() + cannon.getPicHeight() / 2 * pos);
                    cannon.getPicMatrix().preScale(scale, scale);
                    Thread.sleep(60);
                }
            } catch (Exception e) {
                LogTools.doLogForException(e);
            }
        }).start();
    }

    /** 
     * Get the bottom gold UI component
     */
    public BottomGold getBottomGold() {
        return bottomGold;
    }

    /**
     * Get the bottom time UI component
     */
    public BottomTime getBottomTime() {
        return bottomTime;
    }

    /**
     * Add a button to the layout at specified coordinates
     * @param button the button adapter
     * @param x x coordinate
     * @param y y coordinate
     */
    public void addButton(ButtonAdapter button, float x, float y) {
        button.getPicMatrix().setTranslate(x, y);
        button.setLayout_x(x);
        button.setLayout_y(y);
        allButton.add(new LayoutInfo(button, x, y));
    }

    /**
     * Handle a click at the given coordinates.
     * Checks if the click falls on any button's non-transparent pixel.
     * @param x click x coordinate
     * @param y click y coordinate
     * @return true if a button was clicked, false otherwise
     */
    public boolean onClick(float x, float y) {
        for (LayoutInfo button : allButton) {
            Drawable drawable = button.getDrawable();
            float layoutX = button.getLayout_x();
            float layoutY = button.getLayout_y();

            if (x >= layoutX && x <= layoutX + drawable.getPicWidth() &&
                y >= layoutY && y <= layoutY + drawable.getPicHeight()) {

                // Check if clicked pixel is not transparent
                if (drawable.getCurrentPic().getPixel((int)(x - layoutX), (int)(y - layoutY)) != 0x00000000) {
                    ((Button) drawable).onClick();
                    return true;
                }
            }
        }
        return false;
    }

    // Private constructor for singleton pattern
    private LayoutManager() {}

    /**
     * Get the singleton instance of LayoutManager
     */
    public static LayoutManager getLayoutManager() {
        if (manager == null) {
            manager = new LayoutManager();
        }
        return manager;
    }

    /**
     * Initialize the layout components, including bottom panel and buttons
     */
    public void init() {
        try {
            // Initialize bottom panel
            Bottom bottom = new Bottom();
            GamingInfo.getGamingInfo().setCannonLayoutX(bottom.getLayout_x() + bottom.getPicWidth() / 2);
            GamingInfo.getGamingInfo().setCannonLayoutY(bottom.getLayout_y() + bottom.getPicHeight() / 2);
            GamingInfo.getGamingInfo().getSurface().putDrawablePic(Constant.COMPONENTS_LAYER, bottom);

            // Initialize "up cannon" button on the right side of bottom panel
            ButtonAdapter upCannon = new ButtonAdapter(
                ImageManager.getImageMnagaer().getscaleImageByScreenFromAssets("cannon/add.png"),
                new UpCannonButtonListener());
            addButton(upCannon,
                bottom.getLayout_x() + bottom.getPicWidth(),
                GamingInfo.getGamingInfo().getScreenHeight() - upCannon.getPicHeight());
            GamingInfo.getGamingInfo().getSurface().putDrawablePic(Constant.COMPONENTS_LAYER, upCannon);

            // Initialize "down cannon" button on the left side of bottom panel
            ButtonAdapter downCannon = new ButtonAdapter(
                ImageManager.getImageMnagaer().getscaleImageByScreenFromAssets("cannon/sub.png"),
                new DownCannonButtonListener());
            addButton(downCannon,
                bottom.getLayout_x() - downCannon.getPicWidth(),
                GamingInfo.getGamingInfo().getScreenHeight() - downCannon.getPicHeight());
            GamingInfo.getGamingInfo().getSurface().putDrawablePic(Constant.COMPONENTS_LAYER, downCannon);

            // Initialize bottom gold component to the right of the upCannon button
            bottomGold = new BottomGold(
                (int)(upCannon.getLayout_x() + upCannon.getPicWidth() + GamingInfo.getGamingInfo().getScreenWidth() / 30),
                (int)(upCannon.getLayout_y() + upCannon.getPicHeight() / 3));
            GamingInfo.getGamingInfo().getSurface().putDrawablePic(Constant.COMPONENTS_LAYER, bottomGold);

            // Initialize bottom time component to the left of the downCannon button
            bottomTime = new BottomTime();
            bottomTime.setPosition(
                (int)(downCannon.getLayout_x() - GamingInfo.getGamingInfo().getScreenWidth() / 30 - bottomTime.getPicWidth()),
                (int)(downCannon.getLayout_y() + downCannon.getPicHeight() / 3));
            GamingInfo.getGamingInfo().getSurface().putDrawablePic(Constant.COMPONENTS_LAYER, bottomTime);

        } catch (Exception e) {
            LogTools.doLogForException(e);
        }
    }
}
