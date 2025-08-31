package com.mypro.tools;

/**
 * Utility class for checking intersection between a circle and a rectangle
 * @author Xiloerfan
 *
 */
public class CircleRectangleIntersect {  

    /**
     * Check if the circle intersects with the rectangle body or edges
     * @param x  Circle center x
     * @param y  Circle center y
     * @param X  Rectangle center x
     * @param Y  Rectangle center y
     * @param c  Rectangle height
     * @param k  Rectangle width
     * @param r  Circle radius
     * @return boolean indicating intersection status
     */

    // Check intersection with rectangle body (excluding corners)
    private static boolean sxzy(double x, double y, double X, double Y, double c,  
                                double k, double r) {  
        double xX = x - X;  
        double yY = y - Y;  
        if (((Math.abs(xX) <= k / 2 + r) && (Math.abs(yY) <= c / 2))  
            || (Math.abs(xX) <= k / 2 && (y >= Y + c / 2 && y <= Y + c / 2 + r))  
            || (Math.abs(xX) <= k / 2 && (y >= Y - c / 2 - r && y <= Y - c / 2))) {  
            // Circle intersects with rectangle body or extended edges
            return true;  
        } else {  
            // No intersection with rectangle body
            return false;  
        }  
    }  

    // Check bottom-left corner intersection
    private static boolean zsj(double x, double y, double X, double Y, double c,  
                               double k, double r) {  
        if ((x >= X - k / 2 - r && x <= X - k / 2)  
            && (y >= Y - c / 2 - r && y <= Y - c / 2)  
            && zxjl(x, y, X, Y, c, k, r)) {  
            // Intersects bottom-left corner circle region
            return true;  
        } else {  
            // No intersection with bottom-left corner
            return false;  
        }  
    }  

    // Check bottom-right corner intersection
    private static boolean ysj(double x, double y, double X, double Y, double c,  
                               double k, double r) {  
        if ((x >= X + k / 2 && x <= X + k / 2 + r)  
            && (y >= Y - c / 2 - r && y <= Y - c / 2)  
            && zxjl(x, y, X, Y, c, k, r)) {  
            // Intersects bottom-right corner circle region
            return true;  
        } else {  
            // No intersection with bottom-right corner
            return false;  
        }  
    }  

    // Check top-left corner intersection
    private static boolean zxj(double x, double y, double X, double Y, double c,  
                               double k, double r) {  
        if ((x >= X - k / 2 - r && x <= X - k / 2)  
            && (y >= Y + c / 2 && y <= Y + c / 2 + r)  
            && zxjl(x, y, X, Y, c, k, r)) {  
            // Intersects top-left corner circle region
            return true;  
        } else {  
            // No intersection with top-left corner
            return false;  
        }  
    }  

    // Check top-right corner intersection
    private static boolean yxj(double x, double y, double X, double Y, double c,  
                               double k, double r) {  
        if ((x >= X + k / 2 && x <= X + k / 2 + r)  
            && (y >= Y + c / 2 && y <= Y + c / 2 + r)  
            && zxjl(x, y, X, Y, c, k, r)) {  
            // Intersects top-right corner circle region
            return true;  
        } else {  
            // No intersection with top-right corner
            return false;  
        }  
    }  

    // Check distance from circle center to rectangle corners (circle region)
    private static boolean zxjl(double x, double y, double X, double Y, double c,  
                                double k, double r) {  
        double leftX = X - k / 2;   // Left x of rectangle
        double rightX = X + k / 2;  // Right x of rectangle
        double bottomY = Y - c / 2; // Bottom y of rectangle
        double topY = Y + c / 2;    // Top y of rectangle

        if ((Math.pow((x - leftX), 2) + Math.pow((y - bottomY), 2) <= Math.pow(r, 2))  
            || (Math.pow((x - rightX), 2) + Math.pow((y - bottomY), 2) <= Math.pow(r, 2))  
            || (Math.pow((x - leftX), 2) + Math.pow((y - topY), 2) <= Math.pow(r, 2))  
            || (Math.pow((x - rightX), 2) + Math.pow((y - topY), 2) <= Math.pow(r, 2))) {  
            // Circle overlaps one of the rectangle's corners
            return true;  
        } else {  
            // Circle does not overlap rectangle corners
            return false;  
        }  
    }  

    /**
     * Determines whether a circle intersects with a rectangle.
     * @param x Circle center x
     * @param y Circle center y
     * @param X Rectangle center x
     * @param Y Rectangle center y
     * @param c Rectangle height
     * @param k Rectangle width
     * @param r Circle radius
     * @return true if intersects, false otherwise
     */
    public static boolean isIntersect(double x, double y, double X, double Y,  
                                      double c, double k, double r) {  
        if (sxzy(x, y, X, Y, c, k, r) || zsj(x, y, X, Y, c, k, r)  
            || ysj(x, y, X, Y, c, k, r) || zxj(x, y, X, Y, c, k, r)  
            || yxj(x, y, X, Y, c, k, r)) {  
            // Intersection detected  
            return true;  
        } else {  
            // No intersection  
            return false;  
        }  
    }    
}  
