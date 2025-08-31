package defaultpackage;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* May 30, 2025  
*/
public class StringDemo {

	public static void main(String[] args) {
		String weather = "BRRRR it's cold";
		
		System.out.println(weather.length());
		weather = weather.concat ("!!");
		System.out.println(weather);
		System.out.println(weather.charAt(0)); // indexing

	}

}
