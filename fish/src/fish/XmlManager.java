package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
import java.io.FileInputStream;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

public class XmlManager {
	public static XmlPullParser getXmlParser(String fileName, String encode) {
		try {
			XmlPullParserFactory factory = XmlPullParserFactory.newInstance(
					System.getProperty(XmlPullParserFactory.PROPERTY_NAME),
					Thread.currentThread().getContextClassLoader().getClass());

			factory.setNamespaceAware(true);
			XmlPullParser xml = factory.newPullParser();
			xml.setInput(new FileInputStream(fileName + ".plist"), encode);
			return xml;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public static String getValueByCurrentTag(XmlPullParser xml) {
		try {
			int eventType = xml.next();
			while (true) {
				if (eventType == XmlPullParser.TEXT) {
					return xml.getText().trim();
				} else if (eventType == XmlPullParser.END_DOCUMENT) {
					break;
				}
				eventType = xml.next();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public static boolean gotoTagByTagName(XmlPullParser xml, String tagName) {
		try {
			int eventType = xml.next();
			String key = null;
			while (true) {
				if (eventType == XmlPullParser.START_TAG) {
					key = xml.getName();
					if (key.trim().equals(tagName)) {
						return true;
					}
				} else if (eventType == XmlPullParser.END_DOCUMENT) {
					return false;
				}
				eventType = xml.next();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
}
, 