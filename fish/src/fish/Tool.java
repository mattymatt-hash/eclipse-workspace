package com.mypro.tools;

public class Tool {
    private static final double ARG = 180 / Math.PI;

    /**
     * Calculates the angle between the target and source points.
     * 
     * @param targetX   Target point X coordinate
     * @param targetY   Target point Y coordinate
     * @param sourceX   Source point X coordinate
     * @param sourceY   Source point Y coordinate
     * @return          Angle (in degrees) between target and source
     */
    public static float getAngle(float targetX, float targetY, float sourceX, float sourceY) {
        // atan2 returns angle in radians, multiply by 180/π to convert to degrees
        // Negative sign to adjust direction as needed
        return -(float) (ARG * Math.atan2(targetY - sourceY, targetX - sourceX));
    }
}
