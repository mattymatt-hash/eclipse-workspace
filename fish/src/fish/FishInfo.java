package com.mypro.model;

/**
 * Holds detailed information about a fish type.
 * 
 * @author Xiloerfan
 */
public class FishInfo {
    private int actSpeed = 200;          // Animation speed of fish movement
    private int maxRotate = 90;          // Maximum rotation angle of fish
    private int fishRunSpeed = 60;       // Movement speed of fish
    private int fishShoalMax = 0;        // Maximum number in a shoal (group)
    private int fishInLayer = 1;         // Layer index of fish for drawing order
    private int catchProbability;        // Probability of catching the fish
    private int worth;                   // Worth/value of the fish

    public FishInfo() {}

    public FishInfo(int actSpeed, int maxRotate, int fishRunSpeed, int fishShoalMax, int fishInLayer) {
        this.actSpeed = actSpeed;
        this.maxRotate = maxRotate;
        this.fishRunSpeed = fishRunSpeed;
        this.fishShoalMax = fishShoalMax;
        this.fishInLayer = fishInLayer;
    }

    public int getActSpeed() {
        return actSpeed;
    }

    public void setActSpeed(int actSpeed) {
        this.actSpeed = actSpeed;
    }

    public int getMaxRotate() {
        return maxRotate;
    }

    public void setMaxRotate(int maxRotate) {
        this.maxRotate = maxRotate;
    }

    public int getFishRunSpeed() {
        return fishRunSpeed;
    }

    public void setFishRunSpeed(int fishRunSpeed) {
        this.fishRunSpeed = fishRunSpeed;
    }

    public int getFishShoalMax() {
        return fishShoalMax;
    }

    public void setFishShoalMax(int fishShoalMax) {
        this.fishShoalMax = fishShoalMax;
    }

    public int getFishInLayer() {
        return fishInLayer;
    }

    public void setFishInLayer(int fishInLayer) {
        this.fishInLayer = fishInLayer;
    }

    public int getCatchProbability() {
        return catchProbability;
    }

    public void setCatchProbability(int catchProbability) {
        this.catchProbability = catchProbability;
    }

    public int getWorth() {
        return worth;
    }

    public void setWorth(int worth) {
        this.worth = worth;
    }
}
