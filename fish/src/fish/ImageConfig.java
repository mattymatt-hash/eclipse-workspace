package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
public class ImageConfig {
	private String srcImageFileName;
	private int srcImageWidth;
	private int srcImageHeight;
	private HashMap<String, ActConfig> allActs = new HashMap<String, ActConfig>();

	public static class ActConfig {
		private ImageConfig config;
		private String imageName;
		private int imageX = 0;
		private int imageY = 0;
		private int imageWidth = 0;
		private int imageHeight = 0;
		private int originalWidth = 0;
		private int originalHeight = 0;
		private float offsetX = 0;
		private float offsetY = 0;

		public int getImageX() {
			return imageX;
		}

		public void setImageX(int imageX) {
			this.imageX = imageX;
		}

		public int getImageY() {
			return imageY;
		}

		public void setImageY(int imageY) {
			this.imageY = imageY;
		}

		public int getImageWidth() {
			return imageWidth;
		}

		public void setImageWidth(int imageWidth) {
			this.imageWidth = imageWidth;
		}

		public int getImageHeight() {
			return imageHeight;
		}

		public void setImageHeight(int imageHeight) {
			this.imageHeight = imageHeight;
		}

		public int getOriginalWidth() {
			return originalWidth;
		}

		public void setOriginalWidth(int originalWidth) {
			this.originalWidth = originalWidth;
		}

		public int getOriginalHeight() {
			return originalHeight;
		}

		public void setOriginalHeight(int originalHeight) {
			this.originalHeight = originalHeight;
		}

		public float getOffsetX() {
			return offsetX;
		}

		public void setOffsetX(float offsetX) {
			this.offsetX = offsetX;
		}

		public float getOffsetY() {
			return offsetY;
		}

		public void setOffsetY(float offsetY) {
			this.offsetY = offsetY;
		}

		public String getImageName() {
			return imageName;
		}

		public void setImageName(String imageName) {
			this.imageName = imageName;
		}

		public ImageConfig getConfig() {
			return config;
		}

		public void setConfig(ImageConfig config) {
			this.config = config;
		}
	}

	public String getSrcImageFileName() {
		return srcImageFileName;
	}

	public void setSrcImageFileName(String srcImageFileName) {
		this.srcImageFileName = srcImageFileName;
	}

	public int getSrcImageWidth() {
		return srcImageWidth;
	}

	public void setSrcImageWidth(int srcImageWidth) {
		this.srcImageWidth = srcImageWidth;
	}

	public int getSrcImageHeight() {
		return srcImageHeight;
	}

	public void setSrcImageHeight(int srcImageHeight) {
		this.srcImageHeight = srcImageHeight;
	}

	public HashMap<String, ActConfig> getAllActs() {
		return allActs;
	}

	public void setAllActs(HashMap<String, ActConfig> allActs) {
		this.allActs = allActs;
	}
}
