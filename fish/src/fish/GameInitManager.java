package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
public class GameInitManager {
	private static GameInitManager manager;
	private boolean initing = true;

	public boolean isIniting(){
		return initing;
	}

	private GameInitManager(){}

	public static GameInitManager getGameInitManager(){
		if(manager == null){
			manager = new GameInitManager();
		}
		return manager;
	}

	public void init(){
		ImageManager.getImageMnagaer().initManager();
		initProgress();
		initGame();
    	try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
    	closeProgress();
    	beginGame();
    	initing = false;
	}

	private void initProgress(){
		while(LoadProgress.getLoadProgress()==null);
		GamingInfo.getGamingInfo().getSurface().putDrawablePic(Constant.LOAD_PROGRESS_LAYER, LoadProgress.getLoadProgress());
	} 
	
	private void closeProgress(){
		try{
			if(GamingInfo.getGamingInfo().getSurface()!=null){
				GamingInfo.getGamingInfo().getSurface().removeDrawablePic(Constant.LOAD_PROGRESS_LAYER, LoadProgress.getLoadProgress());
			}
		}catch(Exception e){
			LogTools.doLogForException(e);
		}
	} 
	
    private void initComponents(){
    	LayoutManager.getLayoutManager().init();
    }
    
	private void initGame(){
			this.initComponents();
			ScoreManager.getScoreManager().init();
			ParticleEffectManager.getParticleEffectManager();
			LoadProgress.getLoadProgress().setProgress(10);
			CannonManager.getCannonManager().init();
			LoadProgress.getLoadProgress().setProgress(20);
	        FishManager.getFishMananger().initFish();
	        LoadProgress.getLoadProgress().setProgress(40);
			GamingInfo.getGamingInfo().setShoalManager(new ShoalManager());
			LoadProgress.getLoadProgress().setProgress(60);     
			GamePartManager.getManager().prepare();
			LoadProgress.getLoadProgress().setProgress(80); 
			initSound();
	    	LoadProgress.getLoadProgress().setProgress(90);  	
			CannonManager.getCannonManager().initCannon();
			LoadProgress.getLoadProgress().setProgress(100);
	}
	
	public void stop(){
		try {
			GamingInfo.getGamingInfo().setGaming(false);
			Thread.sleep(1000);
			MusicManager.release();
			FishManager.destroy();
			GamePartManager.getManager().destroy();
			SoundManager.release();
			LoadProgress.getLoadProgress().destroy();
			manager = null;
		} catch (Exception e) {
			LogTools.doLogForException(e);
		}
	}
	
	private void beginGame(){
		GamePartManager.getManager().start();
	}
	
	private void initSound(){
		GamingInfo.getGamingInfo().setSoundManager(SoundManager.getSoundManager());
	}
}
