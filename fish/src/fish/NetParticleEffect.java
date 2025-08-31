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
 * Net particle effect
 * A visual particle effect with particles moving outward in different directions
 * @author Xiloer
 */
public class NetParticleEffect extends DrawableAdapter {
    private static final byte ADD = 1;
    private static final byte REMOVE = 2;
    private static final byte UPDATE = 3;

    // Particle effect images
    private Bitmap[] effectImgs;

    // Active particle effects currently being displayed
    private ArrayList<Particle> effects = new ArrayList<>();

    // New particles to be added
    private ArrayList<Particle> news = new ArrayList<>();

    // Particles to be removed
    private ArrayList<Particle> removes = new ArrayList<>();

    private int indexByDraw;  // Index used in drawing loop
    private Particle particle; // Current particle being drawn
    private boolean isPlay;   // Whether the effect is currently playing

    public NetParticleEffect(Bitmap[] effectImgs) {
        this.effectImgs = effectImgs;
    }

    /**
     * Start playing a particle effect at a specific position and intensity level
     * @param x       X coordinate where effect starts
     * @param y       Y coordinate where effect starts
     * @param level   Intensity level of the effect
     */
    public void playEffect(float x, float y, int level) {
        try {
            isPlay = true;
            startCreateEffectThread(x, y, level);
            startSetEffectThread();
            GamingInfo.getGamingInfo().getSurface().putDrawablePic(Constant.PARTICLE_EFFECT_LAYER, this);
        } catch (Exception e) {
            LogTools.doLogForException(e);
        }
    }

    /**
     * Update the effects list by adding, removing or applying queued changes
     */
    private void updateEffect(byte mode, Particle p) {
        if (mode == ADD) {
            news.add(p);
        } else if (mode == REMOVE) {
            removes.add(p);
        } else if (mode == UPDATE) {
            if (!news.isEmpty()) {
                effects.addAll(news);
                news.clear();
            }
            if (!removes.isEmpty()) {
                effects.removeAll(removes);
                removes.clear();
            }
        }
    }

    /**
     * Starts a thread to update particle positions periodically
     */
    private void startSetEffectThread() {
        new Thread(() -> {
            try {
                while (GamingInfo.getGamingInfo().isGaming()) {
                    while (!GamingInfo.getGamingInfo().isPause() && isPlay) {
                        setEffectMatrix();
                        Thread.sleep(50);
                    }
                    break;
                }
            } catch (Exception e) {
                LogTools.doLogForException(e);
            }
        }).start();
    }

    /**
     * Starts a thread to create new particles continuously
     */
    private void startCreateEffectThread(final float x, final float y, final int level) {
        new Thread(() -> {
            try {
                byte sum = 0;
                float scale;
                while (GamingInfo.getGamingInfo().isGaming() && isPlay) {
                    while (!GamingInfo.getGamingInfo().isPause() && isPlay) {
                        scale = (float) ((Math.random() * level + 1) / 10);
                        switch (sum) {
                            case 0:
                                updateEffect(ADD, new Particle(x, y,
                                        -(float) (Math.random() * 6 + 1),
                                        (float) (Math.random() * 6 + 1),
                                        scale,
                                        effectImgs[(int) (Math.random() * effectImgs.length)]));
                                break;
                            case 1:
                                updateEffect(ADD, new Particle(x, y,
                                        (float) (Math.random() * 6 + 1),
                                        -(float) (Math.random() * 6 + 1),
                                        scale,
                                        effectImgs[(int) (Math.random() * effectImgs.length)]));
                                break;
                            case 2:
                                updateEffect(ADD, new Particle(x, y,
                                        (float) (Math.random() * 6 + 1),
                                        (float) (Math.random() * 6 + 1),
                                        scale,
                                        effectImgs[(int) (Math.random() * effectImgs.length)]));
                                break;
                            case 3:
                                updateEffect(ADD, new Particle(x, y,
                                        -(float) (Math.random() * 6 + 1),
                                        -(float) (Math.random() * 6 + 1),
                                        scale,
                                        effectImgs[(int) (Math.random() * effectImgs.length)]));
                                break;
                        }
                        sum++;
                        if (sum > 3) sum = 0;
                        Thread.sleep((long) (Math.random() * 51));
                    }
                    break;
                }
            } catch (Exception e) {
                LogTools.doLogForException(e);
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
     * Update particle positions and transformations
     */
    public void setEffectMatrix() {
        Particle particle;
        for (int i = 0; i < effects.size(); i++) {
            particle = effects.get(i);
            if (particle.currentLen >= particle.maxLen) {
                updateEffect(REMOVE, particle);
            }

            // Update position by offsets
            particle.currentX += particle.offX;
            particle.currentY += particle.offY;

            // Update matrix for drawing (translate and scale)
            particle.matrix.setTranslate(particle.currentX, particle.currentY);
            particle.matrix.preScale(particle.scale, particle.scale);

            particle.currentLen++;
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
     * Particle class representing a single particle effect
     */
    private class Particle {
        private Bitmap effect;

        /**
         * Current X position of the particle
         */
        public float currentX;

        /**
         * Current Y position of the particle
         */
        public float currentY;

        /**
         * Offset X per update
         */
        public float offX;

        /**
         * Offset Y per update
         */
        public float offY;

        /**
         * Scale of the particle (size multiplier)
         */
        public float scale;

        /**
         * Transformation matrix for this particle
         */
        public Matrix matrix = new JMatrix();

        /**
         * Maximum lifetime length of the particle (in updates)
         */
        public int maxLen = (int) (Math.random() * 20);

        /**
         * Current lifetime length (number of updates)
         */
        public int currentLen;

        /**
         * Constructor
         * @param currentX initial X position
         * @param currentY initial Y position
         * @param offX offset X per frame
         * @param offY offset Y per frame
         * @param scale scale factor for size
         * @param effect bitmap representing the particle image
         */
        public Particle(float currentX, float currentY, float offX, float offY, float scale, Bitmap effect) {
            this.offX = offX * scale;
            this.offY = offY * scale;
            this.scale = scale;
            this.currentX = currentX - effect.getWidth() / 2 * scale;
            this.currentY = currentY - effect.getHeight() / 2 * scale;
            this.matrix.setTranslate(this.currentX, this.currentY);
            this.matrix.preScale(scale, scale);
            this.effect = effect;
        }
    }
}
