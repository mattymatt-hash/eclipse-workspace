package com.mypro.model;

import java.awt.Graphics;

import com.mypro.base.graphics.Bitmap;
import com.mypro.base.graphics.Canvas;
import com.mypro.base.graphics.Paint;
import com.mypro.base.tools.Log;
import com.mypro.manager.ImageManager;
import com.mypro.tools.LogTools;

/**
 * Loading progress bar
 * @author Xiloer
 */
public class LoadProgress extends DrawableAdapter {
    private static LoadProgress obj;

    /**
     * Progress background image
     */
    private Bitmap progressBg;

    /**
     * Progress bar image
     */
    private Bitmap loadProgress;

    /**
     * Loading image
     */
    private Bitmap load;

    /**
     * Current displayed progress image
     */
    private Bitmap currentLoad;

    /**
     * Position of the progress bar image
     */
    private int progress_x;
    private int progress_y;

    /**
     * Position of the loading image inside the progress bar
     */
    private int load_x = 203;
    private int load_y = 46;

    /**
     * Current progress value (0-100)
     */
    private int currentProgress;

    private LoadProgress() {
        try {
            // Load assets, retry until success (potentially blocking)
            while ((this.loadProgress = ImageManager.getImageMnagaer().getBitmapByAssets("progress/login_bg.png")) == null);
            while ((this.load = ImageManager.getImageMnagaer().getBitmapByAssets("progress/login_jd.png")) == null);
            while ((this.progressBg = ImageManager.getImageMnagaer()
                    .sacleImageByWidthAndHeight(
                            ImageManager.getImageMnagaer().getBitmapByAssets("progress/progress_bg.jpg"),
                            GamingInfo.getGamingInfo().getScreenWidth(),
                            GamingInfo.getGamingInfo().getScreenHeight())) == null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Get the singleton LoadProgress instance
     * @return LoadProgress instance
     */
    public static LoadProgress getLoadProgress() {
        try {
            if (obj == null) {
                obj = new LoadProgress();
                obj.setProgress(0);
                obj.progress_x = GamingInfo.getGamingInfo().getScreenWidth() / 2 - obj.currentLoad.getWidth() / 2;
                obj.progress_y = GamingInfo.getGamingInfo().getScreenHeight() / 2 - obj.currentLoad.getHeight() / 2;
            }
        } catch (Exception e) {
            Log.e("LoadProgress", e.toString());
        }
        return obj;
    }

    @Override
    public void onDraw(Canvas canvas, Paint paint) {
        canvas.drawBitmap(progressBg, 0, 0, paint);
        canvas.drawBitmap(currentLoad, progress_x, progress_y, paint);
    }

    /**
     * Set the current progress value (0-100)
     * Updates the displayed progress bar accordingly
     * @param current progress percentage (0-100)
     */
    public void setProgress(int current) {
        try {
            Bitmap currentLoadFlag = loadProgress.copy();
            Graphics g = currentLoadFlag.getImage().getGraphics();
            currentProgress = current;

            // Calculate start x position based on progress
            int startX = load.getWidth() * currentProgress / 100;
            Bitmap flag = load.copy();

            // Make pixels transparent beyond the current progress
            for (int r = 0; r < flag.getWidth(); r++) {
                for (int c = 0; c < flag.getHeight(); c++) {
                    if (r > startX) {
                        flag.setPixel(r, c, 0x00000000);
                    }
                }
            }

            // Draw the cropped progress bar on the currentLoadFlag
            g.drawImage(flag.getImage(), load_x, load_y, null);

            // Scale the image to screen size
            currentLoad = ImageManager.getImageMnagaer().scaleImageByScreen(currentLoadFlag);

        } catch (Exception e) {
            LogTools.doLogForException(e);
            e.printStackTrace();
        }
    }

    /**
     * Destroy the current LoadProgress instance to free resources
     */
    public void destroy() {
        obj = null;
    }

    @Override
    public Bitmap getCurrentPic() {
        return null;
    }

    @Override
    public int getPicWidth() {
        return 0;
    }

    @Override
    public int getPicHeight() {
        return 0;
    }
}
