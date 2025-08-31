package com.mypro.model;

import com.mypro.base.graphics.Bitmap;
import com.mypro.constant.Constant;
import com.mypro.manager.ParticleEffectManager;
import com.mypro.tools.LogTools;

/**
 * Fishing net representation and animation logic.
 * 
 * @author Xiloerfan
 */
public class FishingNet extends DrawableAdapter {
    private Bitmap net;
    private Ammo ammo; // Corresponding ammo for this net

    public FishingNet(Bitmap net, Ammo ammo) {
        this.net = net;
        this.ammo = ammo;
    }

    @Override
    public Bitmap getCurrentPic() {
        return net;
    }

    @Override
    public int getPicWidth() {
        return net.getWidth();
    }

    @Override
    public int getPicHeight() {
        return net.getHeight();
    }

    /**
     * Plays the net animation at the specified position.
     * This method blocks the thread while animating.
     * 
     * @param netX X coordinate of the net center
     * @param netY Y coordinate of the net center
     */
    public void playNetAct(float netX, float netY) {
        try {
            float scale;
            float picHalfWidth = getPicWidth() / 2f;
            float picHalfHeight = getPicHeight() / 2f;

            // Start with small scale and gradually increase
            scale = 0.2f;
            this.getPicMatrix().setTranslate(netX - picHalfWidth * scale, netY - picHalfHeight * scale);
            this.getPicMatrix().preScale(scale, scale);
            GamingInfo.getGamingInfo().getSurface().putDrawablePic(Constant.FISH_NET_LAYER, this);
            Thread.sleep(25);

            // Scale from 0.4 to 1.2 in steps of 0.2
            for (int i = 2; i <= 6; i++) {
                scale = i * 0.2f;
                this.getPicMatrix().setTranslate(netX - picHalfWidth * scale, netY - picHalfHeight * scale);
                this.getPicMatrix().preScale(scale, scale);
                Thread.sleep(25);
            }

            // Slightly larger scale for effect
            this.getPicMatrix().setTranslate(netX - picHalfWidth * 1.25f, netY - picHalfHeight * 1.25f);
            this.getPicMatrix().preScale(1.25f, 1.25f);
            Thread.sleep(25);

            // Shrink back a bit
            this.getPicMatrix().setTranslate(netX - picHalfWidth * 1.10f, netY - picHalfHeight * 1.10f);
            this.getPicMatrix().preScale(1.10f, 1.10f);
            Thread.sleep(25);

            // Reset to original size
            this.getPicMatrix().setTranslate(netX - picHalfWidth, netY - picHalfHeight);

            // Play particle effect for the net
            NetParticleEffect netEffect = ParticleEffectManager.getParticleEffectManager().getNetEffect();
            netEffect.playEffect(netX, netY, ammo.getAmmoQuality());

            // Show net for a set time
            Thread.sleep(Constant.FISHING_NET_SHOW_TINE);

            // Stop particle effect
            netEffect.stopEffect();

            // Remove net drawable from surface
            GamingInfo.getGamingInfo().getSurface().removeDrawablePic(Constant.FISH_NET_LAYER, this);

        } catch (Exception e) {
            LogTools.doLogForException(e);
        }
    }
}
