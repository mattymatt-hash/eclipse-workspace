package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
public class Constant {
    public static int PIC_WIDTH = 64;
    public static int PIC_HEIGHT = 64;
    public static int ON_DRAW_SLEEP = 40;              // Sleep time per frame
    public static float PIC_X_SPEED = 1.5f;
    public static float PIC_Y_SPEED = 2;
    public static int PIC_RUN_SPEED = 1000 / Constant.ON_DRAW_SLEEP;

    // Number of fish on the screen
    public static final int FISH_SUM_IN_SCREEN = 7;

    // Fish initial position types
    public static final int FROM_TOP_LEFT = 0;
    public static final int FROM_BOTTOM_LEFT = 1;
    public static final int FROM_TOP_RIGHT = 2;
    public static final int FROM_BOTTOM_RIGHT = 3;

    public static double RAD = Math.PI / 180;

    public static int FISHING_NET_SHOW_TINE = 1500;     // Fishing net display duration

    // Ammo speed (units per second)
    public static int AMMO_SPEED = 200;

    // Gold speed (units per second)
    public static int Gold_SPEED = 200;

    // Cannon reload time (ms)
    public static int CANNON_RELOAD_TIME = 200;

    // Automatic gold giving interval (seconds)
    public static int GIVE_GOLD_TIME = 180;

    // Minimum gold to keep before auto-giving
    public static int GIVE_GOLD_LESS = 100;

    // Amount of gold given automatically
    public static int GIVE_GOLD = 100;

    // Particle settings
    public static int PARTICLE_COLOR_SUM = 10;
    public static int PARTICLE_SUM = 10;
    public static int AMMO_PARTICLE_SUM = 10;
    public static long PARTICLE_RUN = 30;

    // Layer ordering
    public static int HUNDRED_WATER_RIPPLE_LAYER = 103;
    public static int HUNDRED_POINT_LAYER = HUNDRED_WATER_RIPPLE_LAYER - 1;
    public static int HIGH_POINT_LAYER = HUNDRED_POINT_LAYER - 1;
    public static int CHANGE_CANNON_EFFECT_LAYER = HIGH_POINT_LAYER - 1;
    public static int GUN_LAYER = CHANGE_CANNON_EFFECT_LAYER - 1;
    public static int PARTICLE_EFFECT_LAYER = GUN_LAYER - 1;
    public static int FISH_NET_LAYER = PARTICLE_EFFECT_LAYER - 1;
    public static int AMMO_LAYER = FISH_NET_LAYER - 1;
    public static int COMPONENTS_LAYER = AMMO_LAYER - 1;
    public static int GOLD_LAYER = COMPONENTS_LAYER - 1;
    public static int LOAD_PROGRESS_LAYER = 999;
    public static int BACK_GROUND_LAYER = 0;
}
