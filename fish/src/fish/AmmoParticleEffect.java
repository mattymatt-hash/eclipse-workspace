package com.mypro.model;

import java.util.ArrayList;

import com.mypro.base.graphics.Bitmap;
import com.mypro.base.graphics.Canvas;
import com.mypro.base.graphics.Matrix;
import com.mypro.base.graphics.Paint;
import com.mypro.basecomponet.JMatrix;
import com.mypro.constant.Constant;
import com.mypro.tools.LogTools;

/**
 * Ammo particle effect
 * @author Xiloer
 *
 */
public class AmmoParticleEffect extends DrawableAdapter {
    private static byte ADD = 1;
    private static byte REMOVE = 2;
    private static byte UPDATE = 3;

    // Particle effect images
    private Bitmap effectImgs[];
    private ArrayList<Particle> effects = new ArrayList<Particle>(); 
    private ArrayList<Particle> news = new ArrayList<Particle>(); 
    private ArrayList<Particle> removes = new ArrayList<Particle>(); 
    private int indexByDraw; // Index for drawing particles cyclically
    private Particle particle; // Current particle for cycling use
    private boolean isPlay; // Whether the effect is playing
    private float targetOffsetX, targetOffsetY; // Current target offset, used to calculate initial position based on currentX, currentY
    private float currentX, currentY;

    public AmmoParticleEffect(Bitmap effectImgs[]) {
        this.effectImgs = effectImgs;
    }
    
    /**
     * Play a new particle effect
     * @param targetOffsetX    Target offset X
     * @param targetOffsetY    Target offset Y
     * @param x                Ammo position X
     * @param y                Ammo position Y
     * @param offX             Offset X, determines the movement speed and direction of the particle effect
     * @param offY             Offset Y
     */
    public void playEffect(float targetOffsetX, float targetOffsetY, float x, float y, float offX, float offY) {
        try {
            isPlay = true;
            this.targetOffsetX = targetOffsetX;
            this.targetOffsetY = targetOffsetY;
            startCreateEffectThread(x, y, offX, offY);
            GamingInfo.getGamingInfo().getSurface().putDrawablePic(Constant.PARTICLE_EFFECT_LAYER, this);
        } catch (Exception e) {
            LogTools.doLogForException(e);
        }
    }

    private void updateEffect(byte mode, Particle p) {
        if (mode == ADD) {
            news.add(p);
        } else if (mode == REMOVE) {
            removes.add(p);
        } else if (mode == UPDATE) {
            if (news.size() > 0) {
                effects.addAll(news);
                news.clear();
            }
            if (removes.size() > 0) {
                effects.removeAll(removes);
                removes.clear();
            }
        }
    }

    /**
     * Start the thread to create particles continuously
     */
    private void startCreateEffectThread(final float x, final float y, final float offX, final float offY) {
        this.currentX = x;
        this.currentY = y;
        new Thread(new Runnable() {            
            @Override
            public void run() {
                try {
                    while (GamingInfo.getGamingInfo().isGaming()) {
                        while (!GamingInfo.getGamingInfo().isPause() && isPlay) {
                            updateEffect(ADD, new Particle(currentX, currentY, offX, offY, 0.5f,
                                effectImgs[(int)(Math.random() * effectImgs.length)]));
                            Thread.sleep((long)(Math.random() * 201));
                        }
                        break;
                    }
                } catch (Exception e) {
                    LogTools.doLogForException(e);
                }
            }
        }).start();
    }

    @Override
    public void onDraw(Canvas canvas, Paint paint) {
        updateEffect(UPDATE, null);
        indexByDraw = 0;
        while (GamingInfo.getGamingInfo().isGaming()) {
            while (!GamingInfo.getGamingInfo().isPause() && isPlay && indexByDraw < effects.size()) {
                particle = effects.get(indexByDraw);
                canvas.drawBitmap(particle.effect, particle.matrix, paint);
                indexByDraw++;
            }
            break;
        }
    }

    /**
     * Stop the particle effect
     */
    public void stopEffect() {
        this.isPlay = false;
        GamingInfo.getGamingInfo().getSurface().removeDrawablePic(Constant.PARTICLE_EFFECT_LAYER, this);
    }

    /**
     * Update particle positions
     */
    public void setEffectMatrix(float currentX, float currentY) {
        this.currentX = currentX;
        this.currentY = currentY;
        Particle particle;
        for (int i = 0; i < effects.size(); i++) {
            particle = effects.get(i);
            particle.offX -= particle.offX * 0.05f;
            particle.offY -= particle.offY * 0.05f;
            particle.scale -= particle.scale * 0.05f;
            particle.currentX = particle.currentX + particle.offX;
            particle.currentY = particle.currentY + particle.offY;
            particle.matrix.setTranslate(particle.currentX, particle.currentY);
            particle.matrix.preScale(particle.scale, particle.scale);
            if (particle.scale < 0.1) {
                updateEffect(REMOVE, particle);
            }
        }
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

    /**
     * Particle class
     * @author Xiloer
     *
     */
    private class Particle {
        private Bitmap effect;
        /**
         * Current particle X coordinate
         */
        public float currentX;
        /**
         * Current particle Y coordinate
         */
        public float currentY;
        /**
         * Offset X
         */
        public float offX;
        /**
         * Offset Y
         */
        public float offY;
        /**
         * Scale (size)
         */
        public float scale;
        /**
         * Transformation matrix
         */
        public Matrix matrix = new JMatrix();

        /**
         * 
         * @param currentX
         * @param currentY
         * @param offX
         * @param offY
         * @param scale
         * @param effect
         */
        public Particle(float currentX, float currentY, float offX, float offY, float scale, Bitmap effect) {
            this.offX = offX;
            this.offY = offY;
            this.scale = scale;
            this.currentX = currentX - effect.getWidth() / 2 * scale + targetOffsetX;
            this.currentY = currentY - effect.getHeight() / 2 * scale + targetOffsetY;
            this.matrix.setTranslate(this.currentX, this.currentY);
            this.matrix.preScale(scale, scale);
            this.effect = effect;
        }
    }
}
