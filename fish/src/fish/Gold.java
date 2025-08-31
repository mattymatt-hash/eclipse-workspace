package com.mypro.model;

import com.mypro.base.graphics.Bitmap;

/**
 * Represents a gold coin animation.
 * Supports cycling through multiple Bitmap frames to create an animation.
 * 
 * Author: Xiloerfan
 */
public class Gold extends DrawableAdapter {
    private Bitmap[] goldFrames;      // Array of bitmaps for animation frames
    private int currentPicId;         // Current frame index

    // Flag indicating whether the gold animation is playing
    private boolean playGoldPicAct;

    // Runnable for animation logic (e.g., frame updates)
    private Runnable goldActThread;

    public Gold(Bitmap[] goldFrames) {
        this.goldFrames = goldFrames;
    }

    public void setCurrentPicId(int currentPicId) {
        this.currentPicId = currentPicId;
    }

    public int getCurrentPicId() {
        return currentPicId;
    }

    /**
     * Returns the number of animation frames.
     */
    public int getPicLength() {
        return goldFrames.length;
    }

    @Override
    public Bitmap getCurrentPic() {
        return goldFrames[currentPicId];
    }

    @Override
    public int getPicWidth() {
        return getCurrentPic().getWidth();
    }

    @Override
    public int getPicHeight() {
        return getCurrentPic().getHeight();
    }

    public Runnable getGoldActThread() {
        return goldActThread;
    }

    public void setGoldActThread(Runnable goldActThread) {
        this.goldActThread = goldActThread;
    }

    public boolean isPlayGoldPicAct() {
        return playGoldPicAct;
    }

    public void setPlayGoldPicAct(boolean playGoldPicAct) {
        this.playGoldPicAct = playGoldPicAct;
    }
}
