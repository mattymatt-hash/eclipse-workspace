package com.mypro.model.componets;

import com.mypro.base.graphics.Canvas;
import com.mypro.base.graphics.Paint;
import com.mypro.model.DrawableAdapter;

/**
 * Base class for UI components
 * @author Xiloerfan
 */
public abstract class Componet extends DrawableAdapter {
    
    /**
     * Component's position on the screen (x, y)
     */
    private float layout_x;
    private float layout_y;

    /**
     * Get the X position of the component on the screen
     * @return x coordinate
     */
    public float getLayout_x() {
        return layout_x;
    }

    /**
     * Set the X position of the component on the screen
     * @param layout_x x coordinate
     */
    public void setLayout_x(float layout_x) {
        this.layout_x = layout_x;
    }

    /**
     * Get the Y position of the component on the screen
     * @return y coordinate
     */
    public float getLayout_y() {
        return layout_y;
    }

    /**
     * Set the Y position of the component on the screen
     * @param layout_y y coordinate
     */
    public void setLayout_y(float layout_y) {
        this.layout_y = layout_y;
    }

    /**
     * Draw the component on the canvas
     */
    public void onDraw(Canvas canvas, Paint paint) {
        canvas.drawBitmap(this.getCurrentPic(), layout_x, layout_y, paint);
    }
}
