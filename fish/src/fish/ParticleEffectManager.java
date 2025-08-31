package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
import Bitmap;
import Constant;
import AmmoParticleEffect;
import GoldParticleEffect;
import NetParticleEffect;
import LogTools;

public class ParticleEffectManager {
	private static ParticleEffectManager manager;
	private Bitmap goldStartParticleImg;
	private Bitmap startParticleImg;
	private Bitmap[] startParticleImgs;
	
	private ParticleEffectManager(){
		try {
			startParticleImg = ImageManager.getImageMnagaer().getscaleImageByScreenFromAssets("cannon/stars.png");
			goldStartParticleImg = ImageManager.getImageMnagaer().getscaleImageByScreenFromAssets("cannon/tenstar.png");
			createColorfulParticleImgs();
		} catch (Exception e) {
			LogTools.doLogForException(e);
		}
	}

	private void createColorfulParticleImgs(){
		startParticleImgs = new Bitmap[Constant.PARTICLE_COLOR_SUM];
		for(int i = 0; i < Constant.PARTICLE_COLOR_SUM; i++){
			startParticleImgs[i] = createColorfulParticleImg(getColor(i));
		}
	}

	private Bitmap createColorfulParticleImg(int color){
		Bitmap img = Bitmap.createBitmap(startParticleImg);
		for(int r = 0; r < img.getWidth(); r++){
			for(int l = 0; l < img.getHeight(); l++){
				if(img.getPixel(r, l) == 0x00000000){
					continue;
				}
				img.setPixel(r, l, color);
			}
		}
		return img;
	}

	private int getColor(int i){
		switch(i){
			case 0: return 0xffffd700;
			case 1: return 0xffff7f00;
			case 2: return 0xffff3e96;
			case 3: return 0xffc7c7c7;
			case 4: return 0xffbfefff;
			case 5: return 0xff76eec6;
			case 6: return 0xff4b0082;
			case 7: return 0xff00b2ee;
			case 8: return 0xff9f79ee;
			case 9: return 0xffd1d1d1;
		}
		return 0xffffffff;
	}

	public static ParticleEffectManager getParticleEffectManager(){
		if(manager == null){
			manager = new ParticleEffectManager();
		}
		return manager;
	}

	public NetParticleEffect getNetEffect(){
		return new NetParticleEffect(startParticleImgs);
	}

	public AmmoParticleEffect getAmmoEffect(){
		return new AmmoParticleEffect(startParticleImgs);
	}

	public GoldParticleEffect getGoldEffect(){
		return new GoldParticleEffect(goldStartParticleImg);
	}
}
