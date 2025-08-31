package com.mypro.threads;

import com.mypro.constant.Constant;
import com.mypro.manager.HeadFish;
import com.mypro.manager.PathManager;
import com.mypro.model.GamingInfo;
import com.mypro.model.fish.Fish;
import com.mypro.tools.LogTools;

public class FishRunThread extends Thread {
    private boolean isRun;                                               // Whether the thread is running
    private HeadFish fish;                                               // The main fish controlled by this thread
    private boolean fishIsOut;                                           // Whether the fish is out of the screen
    private int fish_speed = 1000 / Constant.ON_DRAW_SLEEP;              // Movement speed, sleep time between screen refreshes
    private float fishrunSpeed;                                          // Speed used for rotation and movement calculations

    public FishRunThread(HeadFish fish) {
        super();
        this.fish = fish;
        fishrunSpeed = (fish.getFish().getFishInfo().getFishRunSpeed() / Constant.ON_DRAW_SLEEP); 
        // Calculate speed based on fish run speed and frame refresh time
    }

    public void run() {
        int[][] path = PathManager.getDefaultPath(fish);
        while (GamingInfo.getGamingInfo().isGaming()) {
            while (isRun && !GamingInfo.getGamingInfo().isPause()) {
                for (int[] pathMode : path) {
                    if (fishIsOut || !isRun) {
                        break;
                    }
                    // If path mode is rotation mode
                    if (pathMode[0] == PathManager.PATH_MODE_ROTATE) {
                        /**
                         * Determine if the fish head is in the first or second quadrant,
                         * to decide the rotation direction accordingly
                         */
                        // For quadrants 1 and 2
                        if (fish.getFish_X() <= GamingInfo.getGamingInfo().getScreenWidth() / 2
                                && fish.getFish_Y() <= GamingInfo.getGamingInfo().getScreenHeight() / 2
                                || fish.getFish_X() > GamingInfo.getGamingInfo().getScreenWidth() / 2
                                && fish.getFish_Y() <= GamingInfo.getGamingInfo().getScreenHeight() / 2) {
                            // If fish head faces left (rotation between 90° and 270°, or -90° and -270°)
                            if (fish.getCurrentRotate() >= 90
                                    && fish.getCurrentRotate() <= 270
                                    || fish.getCurrentRotate() <= -90
                                    && fish.getCurrentRotate() >= -270) {
                                rotateLeftFish(pathMode[1]);
                            } else {
                                rotateRightFish(pathMode[1]);
                            }
                        // For quadrants 3 and 4
                        } else {
                            // If fish head faces left
                            if (fish.getCurrentRotate() >= 90
                                    && fish.getCurrentRotate() <= 270
                                    || fish.getCurrentRotate() <= -90
                                    && fish.getCurrentRotate() >= -270) {
                                rotateRightFish(pathMode[1]);
                            } else {
                                rotateLeftFish(pathMode[1]);
                            }
                        }
                    // If path mode is straight movement
                    } else {
                        goStraight(pathMode[1]);
                    }
                }
                if (!fishIsOut) {
                    // Get a new path for the next movement after finishing the current path
                    path = PathManager.getDefaultPath(fish);
                } else {
                    while (isRun && GamingInfo.getGamingInfo().isGaming()) {
                        // If fish is out of screen, keep moving straight once
                        goStraight(100);
                    }
                }
            }
            break;
        }
    }

    /**
     * Move the shoal of fish following the head fish
     */
    private void moveShoal() {
        try {
            if (fish.getShoal() == null) {
                return;
            }
            for (Fish fishFlag : fish.getShoal()) {
                if (!fishFlag.isCanRun() || !fishFlag.isAlive()) {
                    continue;
                }
                fishFlag.getFishOutlinePoint()[0] = (int) (fish.getFishOutlinePoint()[0] - fishFlag.getDistanceHeadFishX());
                fishFlag.getFishOutlinePoint()[1] = (int) (fish.getFishOutlinePoint()[1] - fishFlag.getDistanceHeadFishX());
                fishFlag.getFishOutlinePoint()[2] = (int) (fish.getFishOutlinePoint()[2] - fishFlag.getDistanceHeadFishY());
                fishFlag.getFishOutlinePoint()[3] = (int) (fish.getFishOutlinePoint()[3] - fishFlag.getDistanceHeadFishY());
                fishFlag.getPicMatrix().setTranslate(fish.getFish_X() - fishFlag.getDistanceHeadFishX(), fish.getFish_Y() - fishFlag.getDistanceHeadFishY());
                fishFlag.getPicMatrix().preRotate(-fish.getCurrentRotate(), fishFlag.getFishRotatePoint_X(), fishFlag.getFishRotatePoint_Y());
            }
        } catch (Exception e) {
            // Exception ignored
        }
    }

    /**
     * Move fish straight according to length
     * 
     * @param len length to move
     * @return true if fish goes out of screen
     */
    private void goStraight(int len) {
        // If fish is newly created, move straight with special logic and rotation
        if (fish.isNew()) {
            fish.setNew(false);
            while (GamingInfo.getGamingInfo().isGaming()) {
                while (isRun && !GamingInfo.getGamingInfo().isPause()) {
                    setFishOutlintPoint(0);
                    if (fish.getCurrentFromPoint() <= 1) {
                        fish.setFish_X(fish.getFish_X() + fishrunSpeed);
                    } else {
                        fish.setFish_X(fish.getFish_X() - fishrunSpeed);
                    }
                    moveShoal();
                    // Check if fish is out of screen and not marked as out yet
                    if (isAtOut() && !fishIsOut) {
                        setFishAtOut();
                        break;
                    }
                    // Stop moving if length is reached
                    if ((len -= fishrunSpeed) <= 0) {
                        break;
                    }
                    try {
                        Thread.sleep(fish_speed);
                    } catch (Exception e) {
                        // Ignore sleep interruption
                    }
                }
                break;
            }
        } else {
            fishRun(0, len);
        }
    }

    /**
     * Rotate fish left by angle and move
     * 
     * @param angle rotation angle
     */
    private void rotateLeftFish(int angle) {
        fishRun(1, angle);
    }

    /**
     * Rotate fish right by angle and move
     * 
     * @param angle rotation angle
     */
    private void rotateRightFish(int angle) {
        fishRun(-1, angle);
    }

    /**
     * Move fish according to mode and length
     * @param mode 1: rotate left, -1: rotate right, 0: straight
     * @param len length to move
     */
    private void fishRun(int mode, int len) {
        int sumLen = 0;
        while (GamingInfo.getGamingInfo().isGaming()) {
            while (isRun && !GamingInfo.getGamingInfo().isPause()) {
                // Update bounding points of fish based on current rotation
                setFishOutlintPoint(fish.getCurrentRotate());
                // Update rotation angle
                fish.setCurrentRotate(fish.getCurrentRotate() + mode);
                // Update fish position based on current rotation and speed
                fish.setFish_X(fish.getFish_X() + (float) (fishrunSpeed * Math.cos(Math.toRadians(fish.getCurrentRotate()))));
                fish.setFish_Y(fish.getFish_Y() + (float) (fishrunSpeed * Math.sin(Math.toRadians(fish.getCurrentRotate())) * -1));
                moveShoal();
                // Check if fish is out of screen and not marked out yet
                if (isAtOut() && !fishIsOut) {
                    setFishAtOut();
                    break;
                }
                // Stop moving after reaching the total length
                if (++sumLen == len) {
                    break;
                }
                try {
                    Thread.sleep(fish_speed);
                } catch (Exception e) {
                    // Ignore
                }
            }
            break;
        }
    }

    /**
     * Calculate fish bounding rectangle points based on rotation angle
     * 
     * @param rotateAngle current rotation angle of fish
     */
    private void setFishOutlintPoint(int rotateAngle) {
        fish.clearFishOutlinePoint(); // Clear previous bounding points
        int flagX = 0, flagY = 0;
        // Top-left point after rotation
        fish.getFishOutlinePoint()[0] = (int) getRotateX(0, 0,
                fish.getFish().getFishRotatePoint_X(), fish.getFish().getFishRotatePoint_Y(), rotateAngle)
                + (int) fish.getFish_X();
        fish.getFishOutlinePoint()[1] = fish.getFishOutlinePoint()[0];
        fish.getFishOutlinePoint()[2] = (int) getRotateY(0, 0,
                fish.getFish().getFishRotatePoint_X(), fish.getFish().getFishRotatePoint_Y(), rotateAngle)
                + (int) fish.getFish_Y();
        fish.getFishOutlinePoint()[3] = fish.getFishOutlinePoint()[2];
        // Bottom-left point after rotation
        flagX = (int) getRotateX(0, fish.getFish().getPicHeight(),
                fish.getFish().getFishRotatePoint_X(), fish.getFish().getFishRotatePoint_Y(), rotateAngle);
        flagY = (int) getRotateY(0, fish.getFish().getPicHeight(),
                fish.getFish().getFishRotatePoint_X(), fish.getFish().getFishRotatePoint_Y(), rotateAngle);
        putFishOutline((int) (flagX + fish.getFish_X()),
                (int) (flagY + fish.getFish_Y()));
        // Top-right point after rotation
        flagX = (int) getRotateX(fish.getFish().getPicWidth(), 0, fish.getFish().getFishRotatePoint_X(), fish.getFish().getFishRotatePoint_Y(), rotateAngle);
        flagY = (int) getRotateY(fish.getFish().getPicWidth(), 0, fish.getFish().getFishRotatePoint_X(), fish.getFish().getFishRotatePoint_Y(), rotateAngle);
        putFishOutline((int) (flagX + fish.getFish_X()),
                (int) (flagY + fish.getFish_Y()));
        // Bottom-right point after rotation
        flagX = (int) getRotateX(fish.getFish().getPicWidth(), fish.getFish().getPicHeight(),
                fish.getFish().getFishRotatePoint_X(), fish.getFish().getFishRotatePoint_Y(), rotateAngle);
        flagY = (int) getRotateY(fish.getFish().getPicWidth(), fish.getFish().getPicHeight(),
                fish.getFish().getFishRotatePoint_X(), fish.getFish().getFishRotatePoint_Y(), rotateAngle);
        putFishOutline((int) (flagX + fish.getFish_X()),
                (int) (flagY + fish.getFish_Y()));
    }

    // Update bounding rectangle with max/min x,y points
    private void putFishOutline(int x, int y) {
        if (fish.getFishOutlinePoint()[1] < x) {
            fish.getFishOutlinePoint()[1] = x;
        } else if (fish.getFishOutlinePoint()[0] > x) {
            fish.getFishOutlinePoint()[0] = x;
        }
        if (fish.getFishOutlinePoint()[3] < y) {
            fish.getFishOutlinePoint()[3] = y;
        } else if (fish.getFishOutlinePoint()[2] > y) {
            fish.getFishOutlinePoint()[2] = y;
        }
    }

    /**
     * Calculate the rotated X coordinate of a point
     * 
     * @param x X before rotation
     * @param y Y before rotation
     * @param rotatePoint_x rotation center X
     * @param rotatePoint_y rotation center Y
     * @param angle rotation angle in radians
     * @return rotated X coordinate
     */
    private float getRotateX(float x, float y, float rotatePoint_x,
            float rotatePoint_y, float angle) {
        return (float) ((x - rotatePoint_x) * Math.cos(angle)
                + (y - rotatePoint_y) * Math.sin(angle) + rotatePoint_x);
    }

    /**
     * Calculate the rotated Y coordinate of a point
     * 
     * @param x X before rotation
     * @param y Y before rotation
     * @param rotatePoint_x rotation center X
     * @param rotatePoint_y rotation center Y
     * @param angle rotation angle in radians
     * @return rotated Y coordinate
     */
    private float getRotateY(float x, float y, float rotatePoint_x,
            float rotatePoint_y, float angle) {
        return (float) (-(x - rotatePoint_x) * Math.sin(angle)
                + (y - rotatePoint_y) * Math.cos(angle) + rotatePoint_y);
    }

    /**
     * Check if fish is out of screen boundaries
     * 
     * @return true if fish is out, false otherwise
     */
    private boolean isAtOut() {
        if (fish.getFishOutlinePoint()[1] < 0
                || fish.getFishOutlinePoint()[0] > GamingInfo.getGamingInfo()
                        .getScreenWidth()
                || fish.getFishOutlinePoint()[3] < 0
                || fish.getFishOutlinePoint()[2] > GamingInfo.getGamingInfo()
                        .getScreenHeight()) {
            return true;
        }
        return false;
    }

    /**
     * Mark fish as out and perform removal operations
     */
    private void setFishAtOut() {
        fishIsOut = true;
        fish.getThread().stopRun();
        fish.getThread().interrupt();
        fish.setThread(null);
        // Remove shoal fish from the game
        if (fish.getShoal() != null) {
            for (Fish f : fish.getShoal()) {
                f.setCanRun(false);
                f.setThread(null);
            }
        }
        // Remove the head fish from the game
        GamingInfo.getGamingInfo().removeHeadFish(fish);
        fish.setIsAlive(false);
        fish = null;
        LogTools.logd("FishRunThread", "FishRunThread: fish is out");
    }

    /**
     * Check if a shoal fish is out of the screen relative to the head fish
     * 
     * @param headFish head fish
     * @param fish shoal fish
     * @return true if out of screen, false otherwise
     */
    public boolean checkFishAtOut(HeadFish headFish, Fish fish) {
        // Calculate boundaries of the shoal fish's bounding rectangle relative to head fish
        int x1 = (int) (fish.getFishOutlinePoint()[0] - headFish.getFish_X() + fish.getFish_X());
        int x2 = (int) (fish.getFishOutlinePoint()[1] - headFish.getFish_X() + fish.getFish_X());
        int y1 = (int) (fish.getFishOutlinePoint()[2] - headFish.getFish_Y() + fish.getFish_Y());
        int y2 = (int) (fish.getFishOutlinePoint()[3] - headFish.getFish_Y() + fish.getFish_Y());
        // Check if shoal fish is out of screen boundaries
        if (x2 < 0
                || x1 > GamingInfo.getGamingInfo().getScreenWidth()
                || y2 < 0
                || y1 > GamingInfo.getGamingInfo().getScreenHeight()) {
            return true;
        }
        return false;
    }

    public void stopRun() {
        isRun = false;
    }

    public void startRun() {
        isRun = true;
    }

    public boolean isRun() {
        return isRun;
    }
}
