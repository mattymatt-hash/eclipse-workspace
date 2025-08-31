package com.mypro.threads;

import com.mypro.model.GamingInfo;
import com.mypro.model.fish.Fish;
import com.mypro.tools.LogTools;

/**
 * Thread for controlling fish animation frames
 * @author Xiloer
 *
 */
public class PicActThread extends Thread {
    private Fish fish;                 // The fish this thread controls animation for
    private boolean notPause = true;  // Whether animation is not paused
    private boolean isAct = true;     // Whether animation should run
    int len;                         // Total number of animation frames
    private boolean isPause = false;  // Whether the thread is currently paused

    public PicActThread(Fish fish) {
        this.fish = fish;
        len = fish.getFishActs();    // Number of frames in the fish's animation
        isPause = false;
    }

    public void run() {
        try {
            while (GamingInfo.getGamingInfo().isGaming()) {
                while (!GamingInfo.getGamingInfo().isPause() && isAct) {
                    while (notPause) {
                        if (fish.getCurrentPicId() + 1 >= fish.getFishActs()) {
                            // Loop back to first frame if reached last frame
                            fish.setCurrentPicId(0);
                        } else {
                            // Move to the next animation frame
                            fish.setCurrentPicId(fish.getCurrentPicId() + 1);
                        }
                        // Sleep according to the fish's animation speed
                        Thread.sleep(fish.getFishInfo().getPicActSpeed());
                    }
                    isPause = true; // Mark thread as paused when notPause becomes false
                }
                break;  // Exit the outer while loop once done
            }
        } catch (Exception e) {
            LogTools.doLogForException(e);
        }
    }

    /**
     * Reset the animation to initial state
     */
    public void reset() {
        len = fish.getFishActs();
        notPause = true;
        isAct = true;
    }

    /**
     * Resume animation playback
     */
    public void play() {
        notPause = true;
        isPause = false;
    }

    /**
     * Pause animation playback
     */
    public void pausePlay() {
        notPause = false;
        while (!isPause) {
            // Wait until the thread has acknowledged pause
        }
    }

    /**
     * Stop animation playback
     */
    public void stopPlay() {
        notPause = false;
        isAct = false;
    }
}
