package com.mypro.model.componets;

import com.mypro.base.graphics.Bitmap;
import com.mypro.base.tools.Log;
import com.mypro.model.DrawableAdapter;
import com.mypro.model.GamingInfo;

public class Cannon extends DrawableAdapter {
    private Bitmap[] cannonImage;
    private int currentId;
    private int gun_rotate_point_x;
    private int gun_rotate_point_y;
    private float x;
    private float y;

    public Cannon(Bitmap[] cannonImage) {
        this.cannonImage = cannonImage;
    }

    public void init() {
        gun_rotate_point_x = this.getPicWidth() / 2;
        gun_rotate_point_y = this.getPicHeight() / 2;
        x = GamingInfo.getGamingInfo().getCannonLayoutX() - gun_rotate_point_x;
        y = GamingInfo.getGamingInfo().getCannonLayoutY() - gun_rotate_point_y;
        this.getPicMatrix().setTranslate(x, y);
    }

    public float getX() {
        return x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
    }

    public int getGun_rotate_point_x() {
        return gun_rotate_point_x;
    }

    public int getGun_rotate_point_y() {
        return gun_rotate_point_y;
    }

    public void shot() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 1; i < cannonImage.length; i++) {
                    try {
                        currentId = i;
                        Thread.sleep(300);
                    } catch (Exception e) {
                        Log.e("Cannon", e.toString());
                    }
                }
                currentId = 0;
            }
        }).start();
    }

    @Override
    public Bitmap getCurrentPic() {
        return cannonImage[currentId];
    }

    @Override
    public int getPicWidth() {
        return cannonImage[currentId].getWidth();
    }

    @Override
    public int getPicHeight() {
        return cannonImage[currentId].getHeight();
    }
}
