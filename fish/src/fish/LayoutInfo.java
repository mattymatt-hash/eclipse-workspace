package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
/**
 * Layout information for drawable objects
 * Used to store drawable and its layout coordinates
 * 
 * Author: Xiloerfan
 */
public class LayoutInfo {
    private Drawable drawable;
    private float layout_x;
    private float layout_y;

    /**
     * Constructor
     * 
     * @param drawable the drawable object
     * @param layout_x x coordinate of the layout
     * @param layout_y y coordinate of the layout
     */
    public LayoutInfo(Drawable drawable, float layout_x, float layout_y) {
        this.drawable = drawable;
        this.layout_x = layout_x;
        this.layout_y = layout_y;
    }

    public Drawable getDrawable() {
        return drawable;
    }

    public void setDrawable(Drawable drawable) {
        this.drawable = drawable;
    }

    public float getLayout_x() {
        return layout_x;
    }

    public void setLayout_x(float layout_x) {
        this.layout_x = layout_x;
    }

    public float getLayout_y() {
        return layout_y;
    }

    public void setLayout_y(float layout_y) {
        this.layout_y = layout_y;
    }
}
