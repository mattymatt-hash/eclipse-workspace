package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
import java.awt.geom.AffineTransform;

import Matrix;

public class JMatrix implements Matrix{
	public AffineTransform trans = new AffineTransform();
	@Override
	public void reset() {
		
		
	}

	@Override
	public void setTranslate(float x, float y) {		
		trans.setToTranslation(x, y);
	}

	@Override
	public void preScale(float x, float y) {
		trans.scale(x, y);
		
	}

	@Override
	public void preRotate(float angle, float x, float y) {
		trans.rotate(Math.toRadians(angle), x, y);
		
	}

}
