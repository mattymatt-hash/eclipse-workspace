package com.mypro.model;

import com.mypro.base.graphics.Bitmap;
import com.mypro.base.graphics.Canvas;
import com.mypro.base.graphics.Paint;
import com.mypro.tools.LogTools;

/**
 * Handles the visual display of gold earned by catching fish.
 * Shows gold value as digit bitmaps scrolling upward.
 * 
 * @author Xiloerfan
 */
public class FishGold extends DrawableAdapter {
    private int gold;               // The amount of gold earned
    private int[] numIndex;         // Array holding the digits of gold
    private Bitmap[] num;           // Bitmap array for digits 0-9 and presumably index 10 is a coin image
    private int layoutY;            // Vertical offset for the rising animation
    private float numShowX, numShowY; // Position to display the gold digits
    private int numPicWidth;        // Width of one digit bitmap

    public FishGold(Bitmap[] num, int gold, float numShowX, float numShowY) {
        try {
            this.numShowX = numShowX;
            this.numShowY = numShowY;
            this.num = num;
            this.gold = gold;
            this.numPicWidth = num[0].getWidth();
            updateNumIndex();
        } catch (Exception e) {
            e.printStackTrace();
            LogTools.doLogForException(e);
        }
    }

    @Override
    public void onDraw(Canvas canvas, Paint paint) {
        try {
            // Draw coin image first (assuming num[10] is a coin)
            canvas.drawBitmap(num[10], numShowX, numShowY - layoutY, paint);
            // Draw each digit next to the coin, offset horizontally
            for (int i = 0; i < numIndex.length; i++) {
                canvas.drawBitmap(num[numIndex[i]], numShowX + ((i + 1) * numPicWidth), numShowY - layoutY, paint);
            }
            layoutY++;  // Move upwards for the animation effect
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Converts gold integer into an array of digits for display
     */
    private void updateNumIndex() {
        String goldStr = String.valueOf(gold);
        numIndex = new int[goldStr.length()];
        for (int i = 0; i < goldStr.length(); i++) {
            numIndex[i] = goldStr.charAt(i) - '0';
        }
    }

    @Override
    public Bitmap getCurrentPic() {
        // This class draws multiple bitmaps dynamically, so no single bitmap to return
        return null;
    }

    @Override
    public int getPicWidth() {
        // Width depends on the number of digits plus coin width, but no fixed width here
        return 0;
    }

    @Override
    public int getPicHeight() {
        return 0;
    }
}
