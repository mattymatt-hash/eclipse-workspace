package defaultpackage;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* May 30, 2025  
*/
public class DogDriver {

	public static void main(String[] args) {
	    Dog rover = new Dog ();
	    Dog copper = new Dog ("Cooper",2,80);
	    
	    rover.printInfo();
	    copper.printInfo();
	   
	    rover.setName ("Rover");
	    rover.setAge (4);
	    rover.setWeight (31);
	    rover.printInfo ();

	    System.out.print("Age: " + rover.getAge());
	}

}
