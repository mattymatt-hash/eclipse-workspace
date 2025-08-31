package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
import GamingInfo;

public class PathManager {
	public static int PATH_MODE_STRAIGHT = 1;
	public static int PATH_MODE_ROTATE = 0;

	public static int[][] getDefaultPath(HeadFish fish){
		if(fish.getFish().getFishInfo().getMaxRotate() == 0){
			return new int[][]{{PATH_MODE_STRAIGHT, GamingInfo.getGamingInfo().getScreenWidth() * 2}};
		}
		int[][] path = new int[4][2];
		int i = 0;
		if(fish.getFish_X() + fish.getFish().getPicWidth() <= 0 || fish.getFish_X() >= GamingInfo.getGamingInfo().getScreenWidth()){
			path[0][0] = PATH_MODE_STRAIGHT;
			path[0][1] = (int)(Math.random() * (GamingInfo.getGamingInfo().getScreenWidth()) + 1);
			i = 1;
		}
		for(; i < 4; i++){
			if(Math.random() > 0.5){
				if(i > 0 && path[i-1][0] == PATH_MODE_STRAIGHT){
					path[i][0] = PATH_MODE_ROTATE;
					path[i][1] = (int)(45 + Math.random() * (fish.getFish().getFishInfo().getMaxRotate() - 45) + 1);
				}else{
					path[i][0] = PATH_MODE_STRAIGHT;
					path[i][1] = (int)(30 + Math.random() * (GamingInfo.getGamingInfo().getScreenHeight() / 2) + 1);
				}
			}else{
				if(i > 0 && path[i-1][0] == PATH_MODE_ROTATE){
					path[i][0] = PATH_MODE_STRAIGHT;
					path[i][1] = (int)(30 + Math.random() * (GamingInfo.getGamingInfo().getScreenHeight() / 2) + 1);
				}else{
					path[i][0] = PATH_MODE_ROTATE;
					path[i][1] = (int)(45 + Math.random() * (fish.getFish().getFishInfo().getMaxRotate() - 45) + 1);
				}
			}
		}
		return path;
	}

	public static int[][] getPath(int Model){
		return null;
	}

	private PathManager(){}
}

