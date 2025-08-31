package fish;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Aug 13, 2025  
*/
public class Log {
	public static void e(String name,String info){
		System.err.println("error:"+name+":"+info);
	}
	
	public static void w(String name,String info){
		System.out.println("warning:"+name+":"+info);
	}
}
