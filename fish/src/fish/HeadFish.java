package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
import java.util.ArrayList;

public class HeadFish {
	private int[] fishOutlinePoint = new int[4];
	private FishRunThread fishRunThread;
	private boolean isNew = true;
	private float fish_x;
	private float fish_y;
	private int currentRotate;
	private float lastX;
	private float lastY;
	private int rotateDirection;
	private Fish fish;
	private ArrayList<Fish> shoal = new ArrayList<Fish>();
	private int currentFromPoint;

	public ArrayList<Fish> getShoal() {
		return shoal;
	}

	public void setShoal(ArrayList<Fish> shoal) {
		this.shoal = shoal;
	}

	public int getCurrentFromPoint() {
		return currentFromPoint;
	}

	public void setCurrentFromPoint(int currentFromPoint) {
		this.currentFromPoint = currentFromPoint;
	}

	public Fish getFish() {
		return fish;
	}

	public void setFish(Fish fish) {
		this.fish = fish;
		this.shoal.add(fish);
	}

	public void setFish_X(float x) {
		this.setLastX(this.fish_x);
		this.fish_x = x;
	}

	public void setFish_Y(float y) {
		this.setLastY(this.fish_y);
		this.fish_y = y;
	}

	public float getFish_X() {
		return this.fish_x;
	}

	public float getFish_Y() {
		return this.fish_y;
	}

	public float getLastX() {
		return lastX;
	}

	public void setLastX(float lastX) {
		this.lastX = lastX;
	}

	public float getLastY() {
		return lastY;
	}

	public void setLastY(float lastY) {
		this.lastY = lastY;
	}

	public int getCurrentRotate() {
		return currentRotate;
	}

	public void setCurrentRotate(int currentRotate) {
		if (currentRotate >= 360 || currentRotate <= -360) {
			this.currentRotate = 0;
		} else {
			this.currentRotate = currentRotate;
		}
	}

	public FishRunThread getFishRunThread() {
		return fishRunThread;
	}

	public void setFishRunThread(FishRunThread fishRunThread) {
		this.fishRunThread = fishRunThread;
	}

	public int getRotateDirection() {
		return rotateDirection;
	}

	public void setRotateDirection(int rotateDirection) {
		this.rotateDirection = rotateDirection;
	}

	public boolean isNew() {
		return isNew;
	}

	public void setNew(boolean isNew) {
		this.isNew = isNew;
	}

	public void clearFishOutlinePoint() {
		fishOutlinePoint[0] = 0;
		fishOutlinePoint[1] = 0;
		fishOutlinePoint[2] = 0;
		fishOutlinePoint[3] = 0;
	}

	public int[] getFishOutlinePoint() {
		return fishOutlinePoint;
	}

	public void setFishOutlinePoint(int[] fishOutlinePoint) {
		this.fishOutlinePoint = fishOutlinePoint;
	}
}
