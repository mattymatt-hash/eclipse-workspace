package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
import java.util.ArrayList;
import java.util.HashMap;

public class CannonManager {
	private boolean canChangeCannon = true;
	private HashMap<Integer,Bitmap[]> bullet = new HashMap<Integer,Bitmap[]>();
	private HashMap<Integer,Cannon> cannon = new HashMap<Integer,Cannon>();
	private Bitmap[] net;
	private Bitmap[] waterRipple;
	private Bitmap[] changeCannonEffect;
	private Bitmap[] laser;
	private boolean shotable;
	private int currentCannonIndex = 1;
	private static CannonManager cannonManager;

	private CannonManager (){

	}

	public void init(){
		try {
			HashMap<String,Bitmap> allImage = ImageManager.getImageMnagaer().getImagesMapByImageConfig(ImageManager.getImageMnagaer().createImageConfigByPlist("cannon/bulletandnet"),ImageManager.getImageMnagaer().scaleNum);
			allImage.putAll(ImageManager.getImageMnagaer().getImagesMapByImageConfig(ImageManager.getImageMnagaer().createImageConfigByPlist("cannon/fire"),ImageManager.getImageMnagaer().scaleNum));
			initGoldNum(allImage);
			initAmmo(allImage);
			initNet(allImage);
			initWaterRipple(ImageManager.getImageMnagaer().getImagesMapByImageConfig(ImageManager.getImageMnagaer().createImageConfigByPlist("cannon/ripple"),ImageManager.getImageMnagaer().scaleNum));
			initCannon(allImage);
			initChangeCannonEffect();
		} catch (Exception e) {
			LogTools.doLogForException(e);
		}
	}

	private void initGoldNum(HashMap<String,Bitmap> allImage){
		StringBuffer numFullName = new StringBuffer();
		int num = 0;
		String numName = "num_";
		ArrayList<Bitmap> allNumList = new ArrayList<Bitmap>();
		while(GamingInfo.getGamingInfo().isGaming()){
			numFullName.delete(0, numFullName.length());
			numFullName.append(numName+num+".png");
			Bitmap numImg = allImage.get(numFullName.toString());
			if(numImg==null){
				break;
			}
			allNumList.add(numImg);
			num++;
		}
		allNumList.add(allImage.get("num_x.png"));
		Bitmap[] imgs = new Bitmap[allNumList.size()];
		for(int i =0;i<allNumList.size();i++){
			imgs[i] = allNumList.get(i);
		}
		ScoreManager.getScoreManager().setGoldNum(imgs);
	}

	private void initChangeCannonEffect(){
		HashMap<String,Bitmap> allEffect = ImageManager.getImageMnagaer().getImagesMapByImageConfig(ImageManager.getImageMnagaer().createImageConfigByPlist("cannon/changefire"),ImageManager.getImageMnagaer().scaleNum);
		StringBuffer effectFullName = new StringBuffer();
		int effectNum = 1;
		String effectName = "paolizi";
		ArrayList<Bitmap> allEffectList = new ArrayList<Bitmap>();
		while(GamingInfo.getGamingInfo().isGaming()){
			effectFullName.delete(0, effectFullName.length());
			if(effectNum<10){
				effectFullName.append(effectName+"_0"+effectNum+".png");
			}else{
				effectFullName.append(effectName+"_"+effectNum+".png");
			}
			Bitmap effect = allEffect.get(effectFullName.toString());
			if(effect==null){
				break;
			}
			allEffectList.add(effect);
			effectNum++;
		}
		changeCannonEffect = new Bitmap[allEffectList.size()];
		for(int i =0;i<allEffectList.size();i++){
			changeCannonEffect[i] = allEffectList.get(i);
		}
	}

	private void initCannon(HashMap<String,Bitmap> allImage){
		StringBuffer cannonFullName = new StringBuffer();
		int cannonNum = 1,subCannonNum = 1;
		String cannonName = "net";
		ArrayList<Bitmap> allCannonList = new ArrayList<Bitmap>();
		while(GamingInfo.getGamingInfo().isGaming()){
			allCannonList.clear();
			subCannonNum = 1;
			cannonFullName.delete(0, cannonFullName.length());
			cannonFullName.append(cannonName+"_"+cannonNum);
			while(GamingInfo.getGamingInfo().isGaming()){
				Bitmap cannon = allImage.get(cannonFullName.toString()+subCannonNum+".png");
				if(cannon==null){
					break;
				}
				allCannonList.add(cannon);
				subCannonNum++;
			}
			if(allCannonList.size()==0){
				break;
			}
			Bitmap[] cannons = new Bitmap[allCannonList.size()];
			for(int i =0;i<allCannonList.size();i++){
				cannons[i] = allCannonList.get(i);
			}
			Cannon cannon_obj = new Cannon(cannons);
			cannon_obj.init();
			cannon.put(cannonNum,cannon_obj);
			cannonNum++;
		}
	}

	public void initCannon(){
		setShotable(false);
		currentCannonIndex = 1;
		resetCannonMatrix(getCannon(currentCannonIndex));
		LayoutManager.getLayoutManager().initCannon(getCannon(currentCannonIndex));
		setShotable(true);
	}

	private void initNet(HashMap<String,Bitmap> allImage){
		StringBuffer netFullName = new StringBuffer();
		int netNum = 1;
		String netName = "net";
		ArrayList<Bitmap> allNetList = new ArrayList<Bitmap>();
		while(GamingInfo.getGamingInfo().isGaming()){
			netFullName.delete(0, netFullName.length());
			netFullName.append(netName+"0"+netNum+".png");
			Bitmap net = allImage.get(netFullName.toString());
			if(net==null){
				break;
			}
			allNetList.add(net);
			netNum++;
		}
		net = new Bitmap[allNetList.size()];
		for(int i =0;i<allNetList.size();i++){
			net[i] = allNetList.get(i);
		}
	}

	private void initWaterRipple(HashMap<String,Bitmap> allImage){
		StringBuffer rippleFullName = new StringBuffer();
		int rippleNum = 1;
		String rippleName = "water_";
		ArrayList<Bitmap> allRippleList = new ArrayList<Bitmap>();
		while(GamingInfo.getGamingInfo().isGaming()){
			rippleFullName.delete(0, rippleFullName.length());
			rippleFullName.append(rippleName+rippleNum+".png");
			Bitmap ripple = allImage.get(rippleFullName.toString());
			if(ripple==null){
				break;
			}
			allRippleList.add(ripple);
			rippleNum++;
		}
		waterRipple = new Bitmap[allRippleList.size()];
		for(int i =0;i<allRippleList.size();i++){
			waterRipple[i] = allRippleList.get(i);
		}
	}

	private void initAmmo(HashMap<String,Bitmap> allImage){
		StringBuffer ammoFullName = new StringBuffer();
		StringBuffer subAmmoFullName = new StringBuffer();
		int ammoNum = 1,subAmmoNum = 1;
		String ammoName = "bullet";
		ArrayList<Bitmap> allAmmoList = new ArrayList<Bitmap>();
		while(GamingInfo.getGamingInfo().isGaming()){
			allAmmoList.clear();
			ammoFullName.delete(0, ammoFullName.length());
			ammoFullName.append(ammoName+"0"+ammoNum+".png");
			Bitmap ammo = allImage.get(ammoFullName.toString());
			if(ammo==null){
				break;
			}
			allAmmoList.add(ammo);
			subAmmoNum = 1;
			ammoFullName.delete(ammoFullName.length()-4, ammoFullName.length());
			while(GamingInfo.getGamingInfo().isGaming()){
				subAmmoFullName.delete(0, subAmmoFullName.length());				
				subAmmoFullName.append(ammoFullName.toString()+"_"+subAmmoNum+".png");
				Bitmap subAmmo = allImage.get(subAmmoFullName.toString());
				if(subAmmo==null){
					break;
				}
				allAmmoList.add(subAmmo);
				subAmmoNum++;
			}
			Bitmap[] bullets = new Bitmap[allAmmoList.size()];
			for(int i =0;i<allAmmoList.size();i++){
				bullets[i] = allAmmoList.get(i);
			}
			bullet.put(ammoNum, bullets);
			ammoNum++;
		}
	}

	public static CannonManager getCannonManager(){
		if(cannonManager==null){
			cannonManager = new CannonManager();
		}
		return cannonManager;
	}

	private Ammo getAmmo(int id){
		Ammo ammo = new Ammo(id);
		ammo.setCurrentPic(this.bullet.get(id),new FishingNet(this.net[id-1],ammo));
		return ammo;
	}

	private Cannon getCannon(int id){
		return this.cannon.get(id);
	}

	public void upCannon(){
		if(!canChangeCannon){
			return;
		}
		canChangeCannon = false;
		setShotable(false);
		if(currentCannonIndex+1>cannon.size()){
			currentCannonIndex = 1;
		}else{
			currentCannonIndex++;
		}
		resetCannonMatrix(getCannon(currentCannonIndex));
		playChangeCannonEffect();
		SoundManager.playSound(SoundManager.SOUND_BGM_CHANGE_CANNON);
		LayoutManager.getLayoutManager().updateCannon(getCannon(currentCannonIndex));	
		canChangeCannon = true;
		setShotable(true);
	}

	public void downCannon(){
		if(!canChangeCannon){
			return;
		}
		canChangeCannon = false;
		setShotable(false);
		if(currentCannonIndex-1==0){
			currentCannonIndex = cannon.size();
		}else{
			currentCannonIndex--;
		}
		resetCannonMatrix(getCannon(currentCannonIndex));
		playChangeCannonEffect();
		SoundManager.playSound(SoundManager.SOUND_BGM_CHANGE_CANNON);
		LayoutManager.getLayoutManager().updateCannon(getCannon(currentCannonIndex));	
		canChangeCannon = true;
		setShotable(true);
	}

	private void playChangeCannonEffect(){
		new Thread(new Runnable() {		
			@Override
			public void run() {
				ChangeCannonEffect changeCannonEffect = new ChangeCannonEffect(CannonManager.this.changeCannonEffect,GamingInfo.getGamingInfo().getScreenWidth()/2,GamingInfo.getGamingInfo().getScreenHeight()/2);
				changeCannonEffect.play();
			}
		}).start();
	}

	private void resetCannonMatrix(Cannon cannon){
		cannon.resetMatrix();
	}

	public void shot(final float targetX,final float targetY){
		if(!isShotable()){
			return;
		}
		if(ScoreManager.getScoreManager().getScore()<=0){
			return;
		}
		playRipple(targetX,targetY);
		ScoreManager.getScoreManager().addScore(-getCannon(currentCannonIndex).getBulletCost());
		rotateCannon(targetX,targetY,getCannon(currentCannonIndex));
		final ShotThread shotThread = new ShotThread(getAmmo(currentCannonIndex),targetX,targetY,getCannon(currentCannonIndex));
		shotThread.setOnShootListener(new ShotThread.OnShootListener() {
			@Override
			public void onShoot(int value) {
				if(value>0){
					ScoreManager.getScoreManager().addScore(value);
				}
				LayoutManager.getLayoutManager().updateScore(ScoreManager.getScoreManager().getScore());
			}
		});
		shotThread.start();
		waitReload();
	}

	private void playRipple(final float targetX,final float targetY){
		new Thread(new Runnable() {
			@Override
			public void run() {
				WaterRipple ripple = new WaterRipple(waterRipple,targetX,targetY);
				ripple.play();
			}
		}).start();
	}

	private void waitReload(){
		setShotable(false);
		new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					Thread.sleep(Constant.RELOAD_TIME);
				} catch (InterruptedException e) {
					LogTools.doLogForException(e);
				}
				setShotable(true);
			}
		}).start();
	}

	private void rotateCannon(float targetX,float targetY,Cannon cannon){
		double dx = targetX - cannon.getX();
		double dy = targetY - cannon.getY();
		double rad = Math.atan2(dy, dx);
		cannon.setRotation((float)(rad*180/Math.PI)-90);
	}

	public void setShotable(boolean shotable) {
		this.shotable = shotable;
	}

	public boolean isShotable() {
		return shotable;
	}

	public int getCurrentCannonIndex() {
		return currentCannonIndex;
	}
}
