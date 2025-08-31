package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
public class GamePartInfo {
	private String partName;
	private String[] fishName;
	private int[] showProbability;
	private int shoalSumInScreen;
	private String nextPart;
	private String bgMusic;
	private String background;
	private int partTime;

	public String[] getFishName() {
		return fishName;
	}
	public void setFishName(String[] fishName) {
		this.fishName = fishName;
	}
	public String getNextPart() {
		return nextPart;
	}
	public void setNextPart(String nextPart) {
		this.nextPart = nextPart;
	}
	public int getPartTime() {
		return partTime;
	}
	public void setPartTime(int partTime) {
		this.partTime = partTime;
	}
	public String getPartName() {
		return partName;
	}
	public void setPartName(String partName) {
		this.partName = partName;
	}
	public String getBgMusic() {
		return bgMusic;
	}
	public void setBgMusic(String bgMusic) {
		this.bgMusic = bgMusic;
	}
	public String getBackground() {
		return background;
	}
	public void setBackground(String background) {
		this.background = background;
	}
	public int getShoalSumInScreen() {
		return shoalSumInScreen;
	}
	public void setShoalSumInScreen(int shoalSumInScreen) {
		this.shoalSumInScreen = shoalSumInScreen;
	}
	public int[] getShowProbability() {
		return showProbability;
	}
	public void setShowProbability(int[] showProbability) {
		this.showProbability = showProbability;
	}
}
