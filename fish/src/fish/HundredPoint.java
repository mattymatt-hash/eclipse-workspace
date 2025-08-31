package com.mypro.model;

import com.mypro.base.graphics.Bitmap;

/**
 * Hundred Point Display
 * Represents the graphical display of the hundred's digit in a score
 * author Xiloerfan
 */
public class HundredPoint extends DrawableAdapter {
    private Bitmap[] images;
    private int currentPicId;

    public HundredPoint(Bitmap[] images) {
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
