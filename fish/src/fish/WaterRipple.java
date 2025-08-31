package com.mypro.model;

import com.mypro.base.graphics.Bitmap;

/**
 * Water Ripple Effect
 * @author Xiloer
 */
public class WaterRipple extends DrawableAdapter {
    private Bitmap[] ripple;  // Array of ripple images
    private int currentId;    // Current frame index

    public WaterRipple(Bitmap[] ripple) {
        this.ripple = ripple;
    }

    public void setCurrentId(int currentId) {
        this.currentId = currentId;
    }

    @Override
    public Bitmap getCurrentPic() {
        return ripple[currentId];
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
