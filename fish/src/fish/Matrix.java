package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/

public interface Matrix {
    public void setTranslate(float x, float y);
    public void reset();
    public void preScale(float x, float y);
    public void preRotate(float angle, float x, float y);
}