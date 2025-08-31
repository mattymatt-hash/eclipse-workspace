package com.mypro.model.interfaces;

import com.mypro.base.graphics.Bitmap;
import com.mypro.base.graphics.Canvas;
import com.mypro.base.graphics.Matrix;
import com.mypro.base.graphics.Paint;

public interface Drawable {
    /**
     * Get the matrix used to rotate and display the image
     */
    public Matrix getPicMatrix();

    /**
     * Get the current bitmap image resource
     */
    public Bitmap getCurrentPic();

    /**
     * Get the width of the image
     */
    public int getPicWidth();

    /**
     * Get the height of the image
     */
    public int getPicHeight();

    /**
     * Draw the image on the screen
     * @param canvas the canvas to draw on
     * @param paint the paint object to use
     */
    public void onDraw(Canvas canvas, Paint paint);
}
