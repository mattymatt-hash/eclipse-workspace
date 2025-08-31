package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
import java.util.ArrayList;

import org.xmlpull.v1.XmlPullParser;

public class GamePartManager {
	private static GamePartManager manager;
	private ArrayList<GamePartInfo> games = new ArrayList<GamePartInfo>();
	private GamePartInfo part;
	private BackGround background;
	private boolean prepared;

	private GamePartManager() {
		try {
			XmlPullParser xml = XmlManager.getXmlParser("config/GamePart", "UTF-8");
			initGamePart(xml);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void prepare() {
		try {
			setBg();
			FishManager.getFishMananger().updateFish(this.part.getFishName());
			prepared = true;
		} catch (Exception e) {
			LogTools.doLogForException(e);
		}
	}

	public void start() {
		if (!prepared) {
			Log.e("GamePartManager", "������û��׼�����Ƿ���ù�prepare������");
			return;
		}
		MusicManager.getMusicManager().playMusicByR(this.part.getBgMusic(), true);
		GamingInfo.getGamingInfo().getShoalManager().start(this.part);
		startGiveGoldThrad();
	}

	private void startGiveGoldThrad() {
		new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					int time = Constant.GIVE_GOLD_TIME;
					BottomTime bt = LayoutManager.getLayoutManager().getBottomTime();
					while (GamingInfo.getGamingInfo().isGaming()) {
						while (!GamingInfo.getGamingInfo().isPause()) {
							if (time == 0) {
								giveGold();
								time = Constant.GIVE_GOLD_TIME;
							}
							bt.updateNumIndex(time);
							time--;
							Thread.sleep(1000);
						}
						break;
					}
				} catch (Exception e) {
					LogTools.doLogForException(e);
				}

			}

			private void giveGold() {
				if (GamingInfo.getGamingInfo().getScore() < Constant.GIVE_GOLD_LESS) {
					GamingInfo.getGamingInfo().setScore(Constant.GIVE_GOLD);
				}
			}
		}).start();
	}

	private void setBg() {
		try {
			if (background == null) {
				background = new BackGround();
				try {
					background.setCurrentPic(ImageManager.getImageMnagaer().sacleImageByWidthAndHeight(
							ImageManager.getImageMnagaer().getBitmapByAssets(this.part.getBackground()),
							GamingInfo.getGamingInfo().getScreenWidth(), GamingInfo.getGamingInfo().getScreenHeight()));
				} catch (Exception e) {
					LogTools.doLogForException(e);
				}
				GamingInfo.getGamingInfo().getSurface().putDrawablePic(Constant.BACK_GROUND_LAYER, background);
			} else {
				try {
					background.setCurrentPic(Bitmap.createScaledBitmap(
							ImageManager.getImageMnagaer().getBitmapByAssets(this.part.getBackground()),
							GamingInfo.getGamingInfo().getScreenWidth(), GamingInfo.getGamingInfo().getScreenHeight(),
							false));
				} catch (Exception e) {
					LogTools.doLogForException(e);
				}
			}
		} catch (Exception e) {
			LogTools.doLogForException(e);
		}

	}

	private void initGamePart(XmlPullParser xml) {
		while (GamingInfo.getGamingInfo().isGaming() && XmlManager.gotoTagByTagName(xml, "key")) {
			GamePartInfo gamePartInfo = new GamePartInfo();
			XmlManager.gotoTagByTagName(xml, "string");
			gamePartInfo.setPartName(XmlManager.getValueByCurrentTag(xml));
			XmlManager.gotoTagByTagName(xml, "string");
			gamePartInfo.setFishName(XmlManager.getValueByCurrentTag(xml).split(";"));
			XmlManager.gotoTagByTagName(xml, "string");
			String probability[] = XmlManager.getValueByCurrentTag(xml).split(";");
			int[] showProbability = new int[probability.length];
			for (int i = 0; i < probability.length; i++) {
				showProbability[i] = Integer.parseInt(probability[i]);
			}
			gamePartInfo.setShowProbability(showProbability);
			XmlManager.gotoTagByTagName(xml, "integer");
			gamePartInfo.setShoalSumInScreen(Integer.parseInt(XmlManager.getValueByCurrentTag(xml)));
			XmlManager.gotoTagByTagName(xml, "integer");
			gamePartInfo.setPartTime(Integer.parseInt(XmlManager.getValueByCurrentTag(xml)));
			XmlManager.gotoTagByTagName(xml, "string");
			gamePartInfo.setNextPart(XmlManager.getValueByCurrentTag(xml));
			XmlManager.gotoTagByTagName(xml, "string");
			gamePartInfo.setBgMusic(XmlManager.getValueByCurrentTag(xml));
			XmlManager.gotoTagByTagName(xml, "string");
			gamePartInfo.setBackground(XmlManager.getValueByCurrentTag(xml));
			this.games.add(gamePartInfo);
		}
		if (this.games.size() > 0) {
			this.part = this.games.get(0);
		}
	}

	public static GamePartManager getManager() {
		if (manager == null) {
			manager = new GamePartManager();
		}
		return manager;
	}

	public void destroy() {
		manager = null;
		System.gc();
	}

}

