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
 * Gold Particle Effect for rendering gold sparkles or similar effects
 * @author Xiloer
 */
public class GoldParticleEffect extends DrawableAdapter {
    private static final byte ADD = 1;
    private static final byte REMOVE = 2;
    private static final byte UPDATE = 3;

    private Bitmap effectImage;                     // Particle image
    private final ArrayList<Particle> particles = new ArrayList<>(); 
    private final ArrayList<Particle> newParticles = new ArrayList<>();
    private final ArrayList<Particle> particlesToRemove = new ArrayList<>();
    private volatile boolean isPlaying;             // Whether the effect is active
    private float targetOffsetX, targetOffsetY;    // Offset relative to the current position
    private float currentX, currentY;               // Current position of the effect

    public GoldParticleEffect(Bitmap effectImage) {
        this.effectImage = effectImage;
    }

    /**
     * Start playing the gold particle effect
     * @param targetOffsetX  X offset for the effect relative to current position
     * @param targetOffsetY  Y offset for the effect relative to current position
     * @param x              Starting X position for particle creation
     * @param y              Starting Y position for particle creation
     * @param offX           Initial offset variation X for particles
     * @param offY           Initial offset variation Y for particles
     */
    public void playEffect(float targetOffsetX, float targetOffsetY, float x, float y, float offX, float offY) {
        isPlaying = true;
        this.targetOffsetX = targetOffsetX;
        this.targetOffsetY = targetOffsetY;
        startCreateEffectThread(x, y, offX, offY);
        GamingInfo.getGamingInfo().getSurface().putDrawablePic(Constant.PARTICLE_EFFECT_LAYER, this);
    }

    /**
     * Manage adding, removing, and updating particles safely
     */
    private synchronized void updateParticles(byte mode, Particle p) {
        if (mode == ADD) {
            newParticles.add(p);
        } else if (mode == REMOVE) {
            particlesToRemove.add(p);
        } else if (mode == UPDATE) {
            if (!newParticles.isEmpty()) {
                particles.addAll(newParticles);
                newParticles.clear();
            }
            if (!particlesToRemove.isEmpty()) {
                particles.removeAll(particlesToRemove);
                particlesToRemove.clear();
            }
        }
    }

    /**
     * Thread to create new particles continuously while playing
     */
    private void startCreateEffectThread(final float x, final float y, final float offX, final float offY) {
        currentX = x;
        currentY = y;
        new Thread(() -> {
            try {
                while (GamingInfo.getGamingInfo().isGaming() && isPlaying) {
                    while (!GamingInfo.getGamingInfo().isPause() && isPlaying) {
                        updateParticles(ADD, new Particle(
                            currentX, currentY,
                            offX + (float)(Math.random() * 5),
                            offY + (float)(Math.random() * 5),
                            0.5f, effectImage));
                        Thread.sleep((long)(Math.random() * 51));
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
        updateParticles(UPDATE, null);
        synchronized(this) {
            for (Particle particle : particles) {
                canvas.drawBitmap(particle.effect, particle.matrix, paint);
            }
        }
    }

    /**
     * Stop the gold particle effect
     */
    public void stopEffect() {
        isPlaying = false;
        GamingInfo.getGamingInfo().getSurface().removeDrawablePic(Constant.PARTICLE_EFFECT_LAYER, this);
    }

    /**
     * Update particle positions and scales relative to the current position plus offset
     */
    public void setEffectMatrix(float currentX, float currentY) {
        this.currentX = currentX + targetOffsetX;
        this.currentY = currentY + targetOffsetY;

        ArrayList<Particle> toRemove = new ArrayList<>();
        synchronized(this) {
            for (Particle particle : particles) {
                particle.offX -= particle.offX * 0.1f;
                particle.offY -= particle.offY * 0.1f;
                particle.scale -= particle.scale * 0.1f;
                particle.currentX -= particle.offX;
                particle.currentY -= particle.offY;
                particle.matrix.setTranslate(particle.currentX, particle.currentY);
                particle.matrix.preScale(particle.scale, particle.scale);

                if (particle.scale < 0.1f) {
                    toRemove.add(particle);
                }
            }
            if (!toRemove.isEmpty()) {
                updateParticles(REMOVE, null);
                particles.removeAll(toRemove);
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
     * Inner class representing a single particle
     */
    private class Particle {
        private Bitmap effect;
        public float currentX, currentY;
        public float offX, offY;
        public float scale;
        public Matrix matrix = new JMatrix();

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
