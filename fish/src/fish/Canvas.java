package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
public interface Canvas {
    public void drawBitmap(Bitmap bitmap, Matrix matrix, Paint paint);

    public void drawBitmap(Bitmap bitmap, float x, float y, Paint paint);
}
