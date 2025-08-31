package com.mypro.threads;

import java.util.ArrayList;

import com.mypro.base.graphics.Matrix;
import com.mypro.constant.Constant;
import com.mypro.manager.CatchFishManager;
import com.mypro.manager.ParticleEffectManager;
import com.mypro.model.Ammo;
import com.mypro.model.AmmoParticleEffect;
import com.mypro.model.GamingInfo;
import com.mypro.model.fish.Fish;
import com.mypro.tools.LogTools;
import com.mypro.tools.Tool;

public class ShotThread extends Thread {
    private float targetX;
    private float targetY;
    private float currentX;
    private float currentY;
    private float ammoRotateX;
    private float ammoRotateY;
    private float speed_x;  // Get the horizontal speed value, i.e., the distance the ammo moves per frame
    private float speed_y;  // Get the vertical speed value
    private int ammo_speed = 1000 / Constant.ON_DRAW_SLEEP; // Ammo movement speed, adjusted to the screen refresh rate
    private Ammo ammo;       // The ammo object
    private boolean ammoActIsRun;  // Whether the ammo's animation is running

    public ShotThread(float targetX, float targetY, Ammo ammo, float fromX, float fromY) {
        this.ammo = ammo;
        currentX = fromX;
        currentY = fromY;
        ammoRotateX = ammo.getPicWidth() / 2;
        ammoRotateY = ammo.getPicHeight() / 2;
        this.targetX = targetX;
        this.targetY = targetY;
        
        float x = Math.abs(this.targetX - fromX); // Get the absolute horizontal distance from start to target
        float y = Math.abs(this.targetY - fromY); // Get the absolute vertical distance from start to target
        float len = (float) Math.sqrt(x * x + y * y); // Distance between start and target
        float time = len / (Constant.AMMO_SPEED / Constant.ON_DRAW_SLEEP); // Frames needed for ammo to reach the target
        speed_x = x / time;  // Calculate the horizontal speed per frame
        speed_y = y / time;  // Calculate the vertical speed per frame
        
        if (targetX < fromX) {
            speed_x = -speed_x;  // Adjust direction if target is to the left
        }
        if (targetY < fromY) {
            speed_y = -speed_y;  // Adjust direction if target is above
        }
    }

    public void run() {
        try {
            // If ammo has multiple frames, start ammo animation thread
            if (ammo.getAmmoPicLenght() > 1) {
                new Thread(this.playAmmoAct()).start();
            }
            
            // Calculate the angle for ammo rotation based on trajectory
            float angle = Tool.getAngle(targetX, targetY, currentX, currentY);
            AmmoParticleEffect effect = ParticleEffectManager.getParticleEffectManager().getAmmoEffect();
            int ammoRadius = ammo.getPicHeight() / 2; // Ammo radius used for positioning the particle effect
            
            // Start the ammo's particle effect at correct offset and position, passing speeds
            effect.playEffect(
                (float) (ammoRadius * Math.cos(Math.toRadians(angle + 180))) + ammoRotateX,
                -(float) (ammoRadius * Math.sin(Math.toRadians(angle + 180))) + ammoRotateY,
                currentX, currentY, speed_x, speed_y);
            
            // Adjust rotation angle for display
            if (angle >= 90) {
                angle = -(angle - 90);
            } else {
                angle = 90 - angle;
            }
            
            // Set up the transformation matrix for ammo's image rotation and position
            Matrix matrix = ammo.getPicMatrix();
            matrix.setTranslate(currentX, currentY);
            matrix.preRotate(angle, ammoRotateX, ammoRotateY);
            
            // Add ammo to the rendering layer, waiting to be drawn
            GamingInfo.getGamingInfo().getSurface()
                .putDrawablePic(Constant.AMMO_LAYER, ammo);
            
            // Move the ammo until it hits something or goes off-screen
            while (GamingInfo.getGamingInfo().isGaming()) {
                while (!GamingInfo.getGamingInfo().isPause()) {
                    matrix.reset();
                    matrix.setTranslate(currentX, currentY);
                    matrix.preRotate(angle, ammoRotateX, ammoRotateY);
                    currentX += speed_x;
                    currentY += speed_y;
                    effect.setEffectMatrix(currentX, currentY);
                    
                    if (checkHit()) {
                        effect.stopEffect();
                        // Remove ammo image on hit
                        GamingInfo.getGamingInfo().getSurface()
                            .removeDrawablePic(Constant.AMMO_LAYER, ammo);
                        
                        // Trigger fish catching logic at current position with this ammo
                        CatchFishManager.getCatchFishManager().catchFishByAmmo(currentX, currentY, ammo);
                        
                        // Remove ammo image again (redundant safety)
                        GamingInfo.getGamingInfo().getSurface()
                            .removeDrawablePic(Constant.AMMO_LAYER, ammo);
                        
                        this.ammoActIsRun = false; // Stop ammo animation
                        break;
                    } else if (currentX - 100 >= GamingInfo.getGamingInfo().getScreenWidth()
                            || currentX + 100 <= 0 || currentY + 100 <= 0) {
                        // Ammo moved off screen, remove it and stop animation
                        effect.stopEffect();
                        GamingInfo.getGamingInfo().getSurface()
                            .removeDrawablePic(Constant.AMMO_LAYER, ammo);
                        this.ammoActIsRun = false;
                        break;
                    }
                    try {
                        Thread.sleep(ammo_speed);
                    } catch (Exception e) {
                        // Ignore sleep interruption
                    }
                }
                break;
            }
        } catch (Exception e) {
            LogTools.doLogForException(e);
        }
    }

    private Runnable playAmmoAct() {
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                ammoActIsRun = true;
                int picIndex = 0;
                try {
                    while (GamingInfo.getGamingInfo().isGaming()) {
                        while (!GamingInfo.getGamingInfo().isPause() && ammoActIsRun) {
                            ammo.setCurrentId(picIndex);
                            picIndex++;
                            if (picIndex == ammo.getAmmoPicLenght()) {
                                picIndex = 0;
                            }
                            Thread.sleep(200); // Frame change speed for ammo animation
                        }
                        break;
                    }
                } catch (Exception e) {
                    // Ignore exceptions here
                }
            }
        };
        return runnable;
    }

    private boolean checkHit() {
        try {
            ArrayList<Fish> allFish = (ArrayList<Fish>) GamingInfo.getGamingInfo().getFish().clone();
            for (Fish fish : allFish) {
                if (currentX > fish.getFishOutlinePoint()[0]
                        && currentX < fish.getFishOutlinePoint()[1]
                        && currentY > fish.getFishOutlinePoint()[2]
                        && currentY < fish.getFishOutlinePoint()[3]) {
                    return true;  // Ammo hit a fish
                }
            }
        } catch (Exception e) {
            LogTools.doLogForException(e);
        }
        return false;
    }
}
