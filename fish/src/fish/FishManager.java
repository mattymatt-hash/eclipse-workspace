package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
public class FishManager {
	private static FishManager fishManager;
	
	private FishManager(){
	}
	
	public static FishManager getFishMananger(){
		if(fishManager==null){
			fishManager = new FishManager();
		}
		return fishManager;
	}

	private HashMap<String,FishInfo> allFishConfig = new HashMap<String,FishInfo>();
	private HashMap<String,ActConfig[]> allFishActConfigs = new HashMap<String,ActConfig[]>();
	private HashMap<String,ActConfig[]> allFishCatchActConfigs = new HashMap<String,ActConfig[]>();
	private HashMap<String,Bitmap[]> allFishActs = new HashMap<String,Bitmap[]>();
	private HashMap<String,Bitmap[]> allFishCatchActs = new HashMap<String,Bitmap[]>();
	private ArrayList<String> allFish = new ArrayList<String>();

	private boolean createable = false;

	public void initFish(){
		try{			
			HashMap<String,ActConfig> configs = new HashMap<String,ActConfig>();
			String fishActConfiges[]; 
			String fishInfoConfig;
			XmlPullParser xml = XmlManager.getXmlParser("fish/FishConfig", "UTF-8");
			XmlManager.gotoTagByTagName(xml, "string");
			fishActConfiges = XmlManager.getValueByCurrentTag(xml).split(";");
			XmlManager.gotoTagByTagName(xml, "string");		
			fishInfoConfig = XmlManager.getValueByCurrentTag(xml);
			xml = null;
			this.initFishAct(configs, fishActConfiges);
			this.initFishInfo(fishInfoConfig);
			
			int fishIndex = 1;
			StringBuffer fishName = new StringBuffer("fish01");
			while(getFishByName(fishName.toString(),configs)){
				fishName.delete(0, fishName.length());
				fishIndex++;
				if(fishIndex<10){
					fishName.append("fish0"+fishIndex);
				}else{
					fishName.append("fish"+fishIndex);
				}
			}
			configs = null;
			fishName = null;
			System.gc();
		}catch(Exception e){
			e.printStackTrace();
			LogTools.doLogForException(e);
		}
	}

	public Fish birthFishByFishName(String fishName){
		if(createable){
			Fish fish = new Fish(getFishActByFishName(fishName),getFishCatchActsByFishName(fishName),allFishConfig.get(fishName));
			return fish;
		}else{
			System.out.println("FishManager:updateFish?");
			return null;
		}
	}	

	public void updateFish(String []fish){
		this.createable = false;
		HashMap<String,Bitmap[]> fishAct = new HashMap<String,Bitmap[]>();
		HashMap<String,Bitmap[]> fishCatchAct = new HashMap<String,Bitmap[]>();
		for(String fishName:fish){
			fishAct.put(fishName, getFishActByFishName(fishName));
			fishCatchAct.put(fishName, getFishCatchActsByFishName(fishName));
		}
		allFishActs = fishAct;
		allFishCatchActs = fishCatchAct;
		this.createable = true;
		ImageManager.getImageMnagaer().clearImageCache();
	}

	public ArrayList<String> getAllFishName(){
		return allFish;
	}

	public static void destroy(){
		fishManager = null;
		System.gc();
	}

	private boolean getFishByName(String fishName,HashMap<String,ActConfig> configs){
		StringBuffer fishFullName = new StringBuffer();
		StringBuffer fishCatchFullName = new StringBuffer();
		int fishNum = 1;
		ArrayList<ActConfig> allActs = new ArrayList<ActConfig>();
		ArrayList<ActConfig> allCatchActs = new ArrayList<ActConfig>();
		while(GamingInfo.getGamingInfo().isGaming()){
			fishFullName.delete(0, fishFullName.length());
			ActConfig fishAct = null;
			if(fishNum<10){
				fishFullName.append(fishName+"_0"+fishNum+".png");
			}else{
				fishFullName.append(fishName+"_"+fishNum+".png");
			}
			fishNum++;
			if((fishAct = configs.get(fishFullName.toString()))!=null){
				allActs.add(fishAct);
			}else{
				break;
			}
		}
		fishFullName = null;
		System.gc();
		fishNum = 1;
		while(GamingInfo.getGamingInfo().isGaming()){
			fishCatchFullName.delete(0, fishCatchFullName.length());
			ActConfig fishCatchAct = null;
			if(fishNum<10){
				fishCatchFullName.append(fishName+"_catch_0"+fishNum+".png");
			}else{
				fishCatchFullName.append(fishName+"_catch_"+fishNum+".png");
			}
			fishNum++;
			if((fishCatchAct = configs.get(fishCatchFullName.toString()))!=null){
				allCatchActs.add(fishCatchAct);
			}else{
				break;
			}
		}
		fishCatchFullName = null;
		System.gc();
		if(allActs.size()==0){
			return false;
		}else{
			ActConfig[] fishActArray = new ActConfig[allActs.size()];
			ActConfig[] fishCatchActsArray = new ActConfig[allCatchActs.size()];
			for(int i =0;i<allActs.size();i++){
				fishActArray[i] = allActs.get(i);
			}
			for(int i =0;i<allCatchActs.size();i++){
				fishCatchActsArray[i] = allCatchActs.get(i);
			}
			allActs = null;
			allCatchActs = null;		
			allFishActConfigs.put(fishName,fishActArray);
			allFishCatchActConfigs.put(fishName,fishCatchActsArray);
			allFish.add(fishName);
			System.gc();
			return true;
		}
	}

	private Bitmap[] getFishActByFishName(String fishName){
		if(allFishActs.get(fishName)==null){
			Bitmap []acts = ImageManager.getImageMnagaer().getImagesByActConfigs(allFishActConfigs.get(fishName),ImageManager.getImageMnagaer().fishScaleNum);
			for(int i =0;i<acts.length;i++){
				acts[i] = ImageManager.getImageMnagaer().rotateImage(180, acts[i]);
			}
			return acts;
		}else{			
			return allFishActs.get(fishName);
		}
	}

	private Bitmap[] getFishCatchActsByFishName(String fishName){
		if(allFishCatchActs.get(fishName)==null){
			Bitmap []acts = ImageManager.getImageMnagaer().getImagesByActConfigs(allFishCatchActConfigs.get(fishName),ImageManager.getImageMnagaer().fishScaleNum);
			for(int i =0;i<acts.length;i++){
				acts[i] = ImageManager.getImageMnagaer().rotateImage(180, acts[i]);
			}
			return acts;
		}else{
			return allFishCatchActs.get(fishName);
		}
	}

	private void initFishInfo(String config){
		try{
			if(config==null){
				throw new Exception("FishManager:fishInfoConfig");
			}
			XmlPullParser xml = XmlManager.getXmlParser(config, "UTF-8");
			while(GamingInfo.getGamingInfo().isGaming()&&XmlManager.gotoTagByTagName(xml, "key")){
				XmlManager.gotoTagByTagName(xml, "string");
				String fishName = XmlManager.getValueByCurrentTag(xml);
				FishInfo fishInfo = new FishInfo();
				XmlManager.gotoTagByTagName(xml, "integer");
				fishInfo.setMaxRotate(Integer.parseInt(XmlManager.getValueByCurrentTag(xml)));
				XmlManager.gotoTagByTagName(xml, "integer");
				fishInfo.setFishRunSpeed(Integer.parseInt(XmlManager.getValueByCurrentTag(xml)));
				XmlManager.gotoTagByTagName(xml, "integer");
				fishInfo.setActSpeed(Integer.parseInt(XmlManager.getValueByCurrentTag(xml)));
				XmlManager.gotoTagByTagName(xml, "integer");
				fishInfo.setFishShoalMax(Integer.parseInt(XmlManager.getValueByCurrentTag(xml)));
				XmlManager.gotoTagByTagName(xml, "integer");
				fishInfo.setFishInLayer(Integer.parseInt(XmlManager.getValueByCurrentTag(xml)));
				XmlManager.gotoTagByTagName(xml, "integer");
				fishInfo.setWorth(Integer.parseInt(XmlManager.getValueByCurrentTag(xml)));
				XmlManager.gotoTagByTagName(xml, "integer");
				fishInfo.setCatchProbability(Integer.parseInt(XmlManager.getValueByCurrentTag(xml)));
				allFishConfig.put(fishName, fishInfo);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
	}

	private void initFishAct(HashMap<String,ActConfig> configs,String fishActConfiges[]){
		try{
			if(fishActConfiges==null){
				throw new Exception("FishManager:fishActConfig");
			}
			for(String actConfig : fishActConfiges){
				configs.putAll(ImageManager.getImageMnagaer().createImageConfigByPlist(actConfig).getAllActs());
			}
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
}
