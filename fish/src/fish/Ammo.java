package com.mypro.model;

import com.mypro.base.graphics.Bitmap;

public class Ammo extends DrawableAdapter {
    private int ammoQuality; // Quality of the ammo
    private FishingNet net;  // The fishing net corresponding to the current ammo
    private Bitmap[] pic;
    // Current picture index
    private int currentId;

    public Ammo(int ammoQuality) {
        this.ammoQuality = ammoQuality;
    }

    public void setCurrentPic(Bitmap[] pic, FishingNet net) {
        this.net = net;
        this.pic = pic;
    }

    public Bitmap getCurrentPic() {
        return pic[currentId];
    }

    public FishingNet getNet() {
        return net;
    }

    public int getAmmoPicLength() {
        return pic.length;
    }

    /**
     * Set the index of the current picture to be displayed.
     * The index corresponds to the position in the picture array.
     * @param currentId
     */
    public void setCurrentId(int currentId) {
        this.currentId = currentId;
    }

    public int getPicWidth() {
        return pic[currentId].getWidth();
    }

    public int getPicHeight() {
        return pic[currentId].getHeight();
    }

    public int getAmmoQuality() {
        return ammoQuality;
    }
}
