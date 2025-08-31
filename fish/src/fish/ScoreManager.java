package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
import java.util.ArrayList;
import java.util.HashMap;

import Bitmap;
import Constant;
import FishGold;
import GamingInfo;
import Gold;
import GoldParticleEffect;
import HighPoint;
import HundredPoint;
import LogTools;

public class ScoreManager {
	private static ScoreManager scoreManager;
	private int gold_speed = 1000 / Constant.ON_DRAW_SLEEP; 
	private Bitmap[] gold;
	private Bitmap[] goldNum;
	private HashMap<Integer, Bitmap[]> highPoint = new HashMap<Integer, Bitmap[]>();
	private HashMap<Integer, Bitmap[]> hundredPoint = new HashMap<Integer, Bitmap[]>();

	private ScoreManager(){}
	public static ScoreManager getScoreManager(){
		if(scoreManager == null){
			scoreManager = new ScoreManager();
		}
		return scoreManager;
	}

	public void addScore(int value, final float showX, final float showY){
		GamingInfo.getGamingInfo().setScore(GamingInfo.getGamingInfo().getScore() + value);
		switch(value){
			case 40:
			case 50:
			case 60:
			case 70:
			case 80:
			case 90:
				showHighPoint(value, showX, showY);
				break;
			case 100:
			case 120:
			case 150:
				showHundredPoint(value, showX, showY);
				break;
			default:
				showGoldNum(value, showX, showY);
				goldRun(showX, showY);
		}
	}

	private void showGoldNum(final int score, final float goldFromX, final float goldFromY){
		new Thread(new Runnable() {					
			@Override
			public void run() {
				try {
					FishGold fg = new FishGold(goldNum, score, goldFromX, goldFromY);
					GamingInfo.getGamingInfo().getSurface().putDrawablePic(Constant.GOLD_LAYER, fg);
					Thread.sleep(1000);
					GamingInfo.getGamingInfo().getSurface().removeDrawablePic(Constant.GOLD_LAYER, fg);
				} catch (Exception e) {
					e.printStackTrace();
					LogTools.doLogForException(e);
				}
			}
		}).start();
	}

	private void goldRun(final float goldFromX, final float goldFromY){
		new Thread(new Runnable() {		
			@Override
			public void run() {			
				final Gold gold = getGold();
				float x = Math.abs(GamingInfo.getGamingInfo().getScreenWidth()/2 - gold.getPicWidth()/2 - goldFromX); 				
				float y = Math.abs(GamingInfo.getGamingInfo().getScreenHeight() - gold.getPicHeight()/2 - goldFromY); 	
				float len = (float) Math.sqrt(x * x + y * y);
				float time = len / (Constant.Gold_SPEED / Constant.ON_DRAW_SLEEP);
				x = x / time;
				y = y / time;
				if (GamingInfo.getGamingInfo().getScreenWidth()/2 < goldFromX) {
					x = -x;
				}			
				float goldX = goldFromX - gold.getPicWidth()/2, goldY = goldFromY - gold.getPicHeight()/2;				
				Runnable goldActThread = new Runnable() {				
					@Override
					public void run() {
						int picIndex = 0;
						gold.setPlayGoldPicAct(true);
						while(GamingInfo.getGamingInfo().isGaming()){
							while(!GamingInfo.getGamingInfo().isPause() && gold.isPlayGoldPicAct()){
								gold.setCurrentPicId(picIndex);
								picIndex++;
								if(picIndex == gold.getPicLength()){
									picIndex = 0;
								}
								try {
									Thread.sleep(100);
								} catch (Exception e) {
									LogTools.doLogForException(e);
								}
							}
							break;
						}
					}
				};
				gold.setGoldActThread(goldActThread);
				gold.getPicMatrix().setTranslate(goldFromX, goldFromY);
				GamingInfo.getGamingInfo().getSurface().putDrawablePic(Constant.GOLD_LAYER, gold);
				GoldParticleEffect effect = ParticleEffectManager.getParticleEffectManager().getGoldEffect();
				float gw = gold.getPicWidth()/2, gh = gold.getPicHeight()/2;
				effect.playEffect(0, 0, goldFromX + gw, goldFromY + gh, x, y);
				new Thread(gold.getGoldActThread()).start();
				while(GamingInfo.getGamingInfo().isGaming()){
					goldX = goldX + x;
					goldY = goldY + y;
					gold.getPicMatrix().setTranslate(goldX, goldY);
					effect.setEffectMatrix(goldX + gw, goldY + gh);
					if(goldY > GamingInfo.getGamingInfo().getScreenHeight()){
						gold.setPlayGoldPicAct(false);
						GamingInfo.getGamingInfo().getSurface().removeDrawablePic(Constant.GOLD_LAYER, gold);
						effect.stopEffect();
						break;
					}
					try {
						Thread.sleep(gold_speed);
					} catch (Exception e) {
						LogTools.doLogForException(e);
					}
				}
			}
		}).start();
		SoundManager.playSound(SoundManager.SOUND_BGM_GOLD);
	}

	private void showHighPoint(final int score, final float goldFromX, final float goldFromY){
		new Thread(new Runnable() {			
			@Override
			public void run() {
				HighPoint hp = new HighPoint(highPoint.get(score));
				hp.getPicMatrix().setTranslate(goldFromX, goldFromY);
				GamingInfo.getGamingInfo().getSurface().putDrawablePic(Constant.HIGH_POINT_LAYER, hp);
				SoundManager.playSound(SoundManager.SOUND_BGM_HIGH_POINT);
				try {
					int showTime = 0;
					int currentId = 0;
					while(GamingInfo.getGamingInfo().isGaming()){
						while(!GamingInfo.getGamingInfo().isPause()){
							hp.setCurrentPicId(currentId);
							currentId++;
							if(currentId == hp.getActPicLength()){
								currentId = 0;
								showTime++;
							}
							if(showTime == 5){		
								break;
							}
							Thread.sleep(100);
						}
						break;
					}
				} catch (Exception e) {
					LogTools.doLogForException(e);
				}
				GamingInfo.getGamingInfo().getSurface().removeDrawablePic(Constant.HIGH_POINT_LAYER, hp);
			}
		}).start();
	}

	private void showHundredPoint(final int score, final float goldFromX, final float goldFromY){
		new Thread(new Runnable() {			
			@Override
			public void run() {
				HundredPoint hp = new HundredPoint(hundredPoint.get(score));
				hp.getPicMatrix().setTranslate(goldFromX, goldFromY);
				GamingInfo.getGamingInfo().getSurface().putDrawablePic(Constant.HUNDRED_POINT_LAYER, hp);
				SoundManager.playSound(SoundManager.SOUND_BGM_HUNDRED_POINT);
				try {
					int showTime = 0;
					int currentId = 0;
					while(GamingInfo.getGamingInfo().isGaming()){
						while(!GamingInfo.getGamingInfo().isPause()){
							hp.setCurrentPicId(currentId);
							currentId++;
							if(currentId == hp.getActPicLength()){
								currentId = 0;
								showTime++;
							}
							if(showTime == 5){		
								break;
							}
							Thread.sleep(100);
						}
						break;
					}
				} catch (Exception e) {
					LogTools.doLogForException(e);
				}
				GamingInfo.getGamingInfo().getSurface().removeDrawablePic(Constant.HUNDRED_POINT_LAYER, hp);
			}
		}).start();
	}

	private Gold getGold(){
		return new Gold(this.gold);
	}

	public static void destroy(){
		scoreManager = null;
	}

	public void init(){
		try {
			initGold(ImageManager.getImageMnagaer().getImagesMapByImageConfig(
				ImageManager.getImageMnagaer().createImageConfigByPlist("score/goldItem"), ImageManager.getImageMnagaer().scaleNum));
			initHighPoint(ImageManager.getImageMnagaer().getImagesMapByImageConfig(
				ImageManager.getImageMnagaer().createImageConfigByPlist("score/highPoint"), ImageManager.getImageMnagaer().scaleNum));
			initHundredPoint(ImageManager.getImageMnagaer().getImagesMapByImageConfig(
				ImageManager.getImageMnagaer().createImageConfigByPlist("score/hundred"), ImageManager.getImageMnagaer().scaleNum));
		} catch (Exception e) {
			LogTools.doLogForException(e);
		}
	}

	private void initGold(HashMap<String, Bitmap> golds){
		StringBuffer goldFullName = new StringBuffer();
		int goldtNum = 1;
		String goldName = "gold";
		ArrayList<Bitmap> allGoldList = new ArrayList<Bitmap>();
		while(GamingInfo.getGamingInfo().isGaming()){
			goldFullName.delete(0, goldFullName.length());
			goldFullName.append(goldName + "0" + goldtNum + ".png");
			Bitmap gold = golds.get(goldFullName.toString());
			if(gold == null){
				break;
			}
			allGoldList.add(gold);
			goldtNum++;
		}
		gold = new Bitmap[allGoldList.size()];
		for(int i = 0; i < allGoldList.size(); i++){
			gold[i] = ImageManager.getImageMnagaer().rotateImage(90, allGoldList.get(i));
		}
	}

	private void initHighPoint(HashMap<String, Bitmap> highPoint){
		StringBuffer highPointFullName = new StringBuffer();
		int highPointBaseNum = 40;
		int highPointNum;
		ArrayList<Bitmap> allHighPointList = new ArrayList<Bitmap>();
		while(GamingInfo.getGamingInfo().isGaming()){
			highPointNum = 1;
			while(GamingInfo.getGamingInfo().isGaming()){
				highPointFullName.delete(0, highPointFullName.length());
				highPointFullName.append("highPoint" + highPointBaseNum + "0" + highPointNum + ".png");
				Bitmap highPoint = highPoint.get(highPointFullName.toString());
				if(highPoint == null){
					break;
				}
				allHighPointList.add(highPoint);
				highPointNum++;
			}
			if(allHighPointList.size() == 0){
				break;
			}
			this.highPoint.put(highPointBaseNum, allHighPointList.toArray(new Bitmap[allHighPointList.size()]));
			allHighPointList.clear();
			highPointBaseNum += 10;
		}
	}

	private void initHundredPoint(HashMap<String, Bitmap> hundredPoint){
		StringBuffer hundredPointFullName = new StringBuffer();
		int hundredPointBaseNum = 100;
		int hundredPointNum;
		ArrayList<Bitmap> allHundredPointList = new ArrayList<Bitmap>();
		while(GamingInfo.getGamingInfo().isGaming()){
			hundredPointNum = 1;
			while(GamingInfo.getGamingInfo().isGaming()){
				hundredPointFullName.delete(0, hundredPointFullName.length());
				hundredPointFullName.append("hundred" + hundredPointBaseNum + "0" + hundredPointNum + ".png");
				Bitmap hundredPoint = hundredPoint.get(hundredPointFullName.toString());
				if(hundredPoint == null){
					break;
				}
				allHundredPointList.add(hundredPoint);
				hundredPointNum++;
			}
			if(allHundredPointList.size() == 0){
				break;
			}
			this.hundredPoint.put(hundredPointBaseNum, allHundredPointList.toArray(new Bitmap[allHundredPointList.size()]));
			allHundredPointList.clear();
			hundredPointBaseNum += 50;
		}
	}

	public Bitmap[] getGold() {
		return gold;
	}
	public void setGold(Bitmap[] gold) {
		this.gold = gold;
	}
}
