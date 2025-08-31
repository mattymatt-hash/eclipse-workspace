package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
public class CatchFishManager {
	private static CatchFishManager manager;
	private CatchFishManager(){
		
	}
	public static CatchFishManager getCatchFishManager(){
		if(manager==null){
			manager = new CatchFishManager();
		}
		return manager;
	}
	public void catchFishByAmmo(final float netX,final float netY,final Ammo ammo){
		new Thread(new Runnable() {
			@Override
			public void run() {
				showNet(netX,netY,ammo);
				catchFish(netX,netY,ammo);
			}
		}).start();
	}
	private void showNet(final float netX,final float netY,final Ammo ammo){
		new Thread(new Runnable() {				
			@Override
			public void run() {
				try {
					SoundManager.playSound(SoundManager.SOUND_BGM_NET);
					ammo.getNet().playNetAct(netX, netY);
				} catch (Exception e) {
					LogTools.doLogForException(e);
				}
			}
		}).start();			
		
	}
	private synchronized void catchFish(float netX,float netY,Ammo ammo){
		ArrayList<Fish> allFish = (ArrayList<Fish>)GamingInfo.getGamingInfo().getFish().clone();
		for(Fish fish:allFish){
			if(!fish.isAlive()){
				continue;
			}
			if(CircleRectangleIntersect.isIntersect(netX, netY, fish.getHeadFish().getFish_X()-fish.getDistanceHeadFishX()+fish.getPicWidth()/2, fish.getHeadFish().getFish_Y()-fish.getDistanceHeadFishY()+fish.getPicHeight()/2, fish.getPicHeight(), fish.getPicWidth(), ammo.getNet().getPicWidth()/2)){
				if(checkCatch(ammo,fish)){
					fish.onCatched(ammo,netX,netY);
				}else{
					fish.onCatch(ammo,netX,netY);
				}				
				if(checkAllCatch(fish)){
					fish.getHeadFish().getFishRunThread().setRun(false);
					GamingInfo.getGamingInfo().getShoalManager().notifyFishIsOutOfScreen();
				}
			}
		}
	}
	private boolean checkCatch(Ammo ammo,Fish fish){
		double probability = ammo.getAmmoQuality()*10+fish.getFishInfo().getCatchProbability();
		if(Math.random()*1000+1<=probability){
			return true;
		}
		return false;
	}
	private synchronized boolean checkAllCatch(Fish fish){
		for(Fish f:fish.getHeadFish().getShoal()){
			if(f.isAlive()){
				return false;
			}
		}
		return true;
	}
}

