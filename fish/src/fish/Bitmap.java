package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
import java.io.Serializable;

public class Bitmap implements Serializable {
    private BufferedImage image;

    public Bitmap(BufferedImage image) {
        this.image = image;
    }

    public Image getImage() {
        return image;
    }

    public int getWidth() {
        return image.getWidth(null);
    }

    public int getHeight() {
        return image.getHeight(null);
    }

    public static Bitmap createScaledBitmap(Bitmap src, int width, int height, boolean tf) {
        BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_4BYTE_ABGR);
        Graphics g = img.getGraphics();
        g.drawImage(src.image, 0, 0, width, height, 0, 0, src.getWidth(), src.getHeight(), null);
        return new Bitmap(img);
    }

    public static Bitmap createBitmap(Bitmap src) {
        return src.copy();
    }

    public Bitmap copy() {
        BufferedImage image = new BufferedImage(this.getWidth(), this.getHeight(), BufferedImage.TYPE_4BYTE_ABGR);
        Graphics g = image.getGraphics();
        g.drawImage(this.image, 0, 0, null);
        return new Bitmap(image);
    }

    public int getPixel(int x, int y) {
        return image.getRGB(x, y);
    }

    public void setPixel(int x, int y, int color) {
        image.setRGB(x, y, color);
    }
}
