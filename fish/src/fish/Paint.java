package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
public interface Paint {
    public void setTypeface(Object obj);
    public void setAntiAlias(boolean tf);
    public void setFilterBitmap(boolean tf);
    public void setDither(boolean tf);
    public void setTextSize(int size);
    public void setColor(int color);
}
