package com.mypro.model;

import com.mypro.base.graphics.Bitmap;

public class BackGround extends DrawableAdapter {
    private Bitmap background;

    public void setCurrentPic(Bitmap background) {
        this.background = background;
    }

    @Override
    public Bitmap getCurrentPic() {
        return background;
    }

    @Override
    public int getPicWidth() {
        return background != null ? background.getWidth() : 0;
    }

    @Override
    public int getPicHeight() {
        return background != null ? background.getHeight() : 0;
    }
}
