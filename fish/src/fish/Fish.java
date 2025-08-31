package com.mypro.model.fish;

import com.mypro.base.graphics.Bitmap;
import com.mypro.base.tools.Log;
import com.mypro.manager.HeadFish;
import com.mypro.manager.ScoreManager;
import com.mypro.model.Ammo;
import com.mypro.model.DrawableAdapter;
import com.mypro.model.FishInfo;
import com.mypro.model.GamingInfo;
import com.mypro.threads.PicActThread;

public class Fish extends DrawableAdapter {
    /**
     * Rotation directions
     */
    public static final int ROTATE_DIRECTION_LEFT = 1;  // Left rotation
    public static final int ROTATE_DIRECTION_RIGHT = 2; // Right rotation

    /**
     * Fish properties and state
     */
    private FishInfo fishInfo;                          // Detailed info about the fish
    private Bitmap[] fishActs;                          // Current swimming animation frames
    private Bitmap[] fishCatchActs;                     // Current caught animation frames
    private PicActThread picActThread;                  // Thread for current animation

    /**
     * Current animation state
     */
    private int currentPicAct = 0;                       // Current swimming frame index
    private int currentCatchPicAct = 0;                  // Current caught frame index
    private boolean isAlive = true;                       // Is the fish alive?
    private float distanceHeadFishX;                      // X offset relative to head fish
    private float distanceHeadFishY;                      // Y offset relative to head fish
    private HeadFish headFish;                             // The head fish (leader)
    private boolean canRun;                                // Can the fish move?
    private int[] fishOutlinePoint = new int[4];          // Fish outline points: x min, x max, y min, y max

    public Fish() {
    }

    public Fish(Bitmap[] fishActs, Bitmap[] fishCatchActs, FishInfo fishInfo) {
        this.fishActs = fishActs;
        this.fishCatchActs = fishCatchActs;
        this.fishInfo = fishInfo;
        this.getPicMatrix().setTranslate(GamingInfo.getGamingInfo().getScreenWidth(), GamingInfo.getGamingInfo().getScreenHeight());
    }

    // Returns whether the fish is currently alive (active on screen)
    public boolean isAlive() {
        return isAlive;
    }

    // Set whether the fish is alive
    public void setAlive(boolean isAlive) {
        this.isAlive = isAlive;
    }

    /**
     * Get X coordinate of rotation point
     */
    public int getFishRotatePoint_X() {
        return getCurrentPic().getWidth() / 2;
    }

    /**
     * Get Y coordinate of rotation point
     */
    public int getFishRotatePoint_Y() {
        return getCurrentPic().getHeight() / 2;
    }

    public PicActThread getPicActThread() {
        return picActThread;
    }

    public void setPicActThread(PicActThread picActThread) {
        this.picActThread = picActThread;
    }

    public float getDistanceHeadFishX() {
        return distanceHeadFishX;
    }

    public void setDistanceHeadFishX(float distanceHeadFishX) {
        this.distanceHeadFishX = distanceHeadFishX;
    }

    public float getDistanceHeadFishY() {
        return distanceHeadFishY;
    }

    public void setDistanceHeadFishY(float distanceHeadFishY) {
        this.distanceHeadFishY = distanceHeadFishY;
    }

    /**
     * Get the number of animation frames for the current state (alive or caught)
     * @return number of frames
     */
    public int getFishActs() {
        if (isAlive()) {
            return fishActs.length;
        } else {
            return fishCatchActs.length;
        }
    }

    /**
     * Set the current animation frame index
     * @param picId frame index
     */
    public void setCurrentPicId(int picId) {
        if (isAlive()) {
            this.currentPicAct = picId;
        } else {
            this.currentCatchPicAct = picId;
        }
    }

    public int getCurrentPicId() {
        if (isAlive()) {
            return currentPicAct;
        } else {
            return currentCatchPicAct;
        }
    }

    public Bitmap getCurrentPic() {
        if (isAlive()) {
            return fishActs[currentPicAct];
        } else {
            return fishCatchActs[currentCatchPicAct];
        }
    }

    public int getPicWidth() {
        return getCurrentPic().getWidth();
    }

    public int getPicHeight() {
        return getCurrentPic().getHeight();
    }

    /**
     * Set swimming animation frames
     * @param fishActs swimming frames
     */
    public void setFishActs(Bitmap[] fishActs) {
        this.fishActs = fishActs;
    }

    /**
     * Set caught animation frames
     * @param fishCatchActs caught frames
     */
    public void setFishCatchActs(Bitmap[] fishCatchActs) {
        this.fishCatchActs = fishCatchActs;
    }

    public FishInfo getFishInfo() {
        return fishInfo;
    }

    public void setFishInfo(FishInfo fishInfo) {
        this.fishInfo = fishInfo;
    }

    /**
     * Returns a new Fish instance with the same properties (clone)
     * @return a new Fish object
     */
    public Fish getFish() {
        return new Fish(this.fishActs, this.fishCatchActs, this.fishInfo);
    }

    /**
     * Called when the fish is about to be caught by an ammo
     * @param ammo the ammo that caught the fish
     * @param targetX X coordinate of catch target
     * @param targetY Y coordinate of catch target
     */
    public void onCatch(Ammo ammo, final float targetX, final float targetY) {
        // Currently does nothing when fish is caught but not confirmed
    }

    /**
     * Called when the fish has been successfully caught by an ammo
     * Plays death animation and updates score
     * @param ammo the ammo that caught the fish
     * @param targetX X coordinate of catch target
     * @param targetY Y coordinate of catch target
     */
    public void onCatched(Ammo ammo, final float targetX, final float targetY) {
        this.setAlive(false);
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    float fishX = getHeadFish().getFish_X() - getDistanceHeadFishX();
                    float fishY = getHeadFish().getFish_Y() - getDistanceHeadFishY();
                    GamingInfo.getGamingInfo().getFish().remove(Fish.this);
                    Thread.sleep(1800);
                    // Add score based on fish worth
                    ScoreManager.getScoreManager().addScore(getFishInfo().getWorth(), fishX, fishY);
                    Thread.sleep(200);
                    Fish.this.getPicActThread().stopPlay();
                    GamingInfo.getGamingInfo().getSurface().removeDrawablePic(Fish.this.getFishInfo().getFishInLayer(), Fish.this);
                } catch (Exception e) {
                    Log.e("Fish_onCatched", e.toString());
                }
            }
        }).start();
    }

    public HeadFish getHeadFish() {
        return headFish;
    }

    public void setHeadFish(HeadFish headFish) {
        this.headFish = headFish;
    }

    public int[] getFishOutlinePoint() {
        return fishOutlinePoint;
    }

    public boolean isCanRun() {
        return canRun;
    }

    public void setCanRun(boolean canRun) {
        this.canRun = canRun;
    }
}
