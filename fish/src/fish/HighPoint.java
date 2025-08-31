package com.mypro.model;

import com.mypro.base.graphics.Bitmap;

/**
 * Score Display
 * Represents the graphical display of the score or high points
 * @author Xiloerfan
 */
public class HighPoint extends DrawableAdapter {
    private Bitmap[] images;
    private int currentPicId;

    public HighPoint(Bitmap[] images) {
        this.images = images;
    }

    /**
     * Get the number of frames in the animation
     * @return number of images
     */
    public int getActPicLength() {
        return images.length;
    }

    /**
     * Set the current frame index
     * @param currentPicId index of the current image
     */
    public void setCurrentPicId(int currentPicId) {
        this.currentPicId = currentPicId;
    }

    @Override
    public Bitmap getCurrentPic() {
        return images[currentPicId];
    }

    @Override
    public int getPicWidth() {
        return getCurrentPic().getWidth();
    }

    @Override
    public int getPicHeight() {
        return getCurrentPic().getHeight();
    }
}
