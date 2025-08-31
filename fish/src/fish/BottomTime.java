package com.mypro.model.componets;

import java.util.HashMap;

import com.mypro.base.graphics.Bitmap;
import com.mypro.base.graphics.Canvas;
import com.mypro.base.graphics.Paint;
import com.mypro.manager.ImageManager;
import com.mypro.model.GamingInfo;
import com.mypro.tools.LogTools;

public class BottomTime extends Componet {
    private int[] num_index = new int[1];
    private Bitmap pic;
    private Bitmap[] num;
    private int numShowX, numShowY;
    private int numPicWidth;

    public BottomTime() {
        try {
            initNum();
            pic = ImageManager.getImageMnagaer().getscaleImageByScreenFromAssets("componet/bottom_time.png");
            numPicWidth = num[0].getWidth();
        } catch (Exception e) {
            LogTools.doLogForException(e);
        }
    }

    public void setPosition(int layoutX, int layoutY) {
        this.setLayout_x(layoutX);
        this.setLayout_y(layoutY);
        numShowX = layoutX + pic.getWidth() / 3;
        numShowY = layoutY + pic.getHeight() / 4;
        this.getPicMatrix().setTranslate(this.getLayout_x(), this.getLayout_y());
    }

    private void initNum() {
        HashMap<String, Bitmap> allNum = ImageManager.getImageMnagaer()
                .getImagesMapByImageConfig(
                        ImageManager.getImageMnagaer().createImageConfigByPlist("componet/num_gold"),
                        ImageManager.getImageMnagaer().scaleNum);
        StringBuffer numFullName = new StringBuffer();
        String numName = "num_";
        num = new Bitmap[10];
        for (int i = 0; i < 10 && GamingInfo.getGamingInfo().isGaming(); i++) {
            numFullName.delete(0, numFullName.length());
            numFullName.append(numName + i + ".png");
            this.num[i] = allNum.get(numFullName.toString());
        }
    }

    @Override
    public void onDraw(Canvas canvas, Paint paint) {
        super.onDraw(canvas, paint);
        for (int i = 0; i < num_index.length; i++) {
            canvas.drawBitmap(num[num_index[i]], numShowX + (i * numPicWidth), numShowY, paint);
        }
    }

    public void updateNumIndex(int time) {
        String num = String.valueOf(time);
        num_index = new int[num.length()];
        int index = 0;
        for (char n : num.toCharArray()) {
            num_index[index] = n - '0';
            index++;
        }
    }

    public Bitmap getCurrentPic() {
        return pic;
    }

    public int getPicWidth() {
        return pic.getWidth();
    }

    public int getPicHeight() {
        return pic.getHeight();
    }
}
