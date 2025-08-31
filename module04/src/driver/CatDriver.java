/**
* Matthew Stevens - Mastevens4@dmacc.edu
* CIS171 <yourCRN>
*6-6-2025
*/


package driver;

import model.Cat;

public class CatDriver {
	public static void main(String[] args) {
		Cat spot = new Cat("Fluffy", 10, 14.2);

		spot.printInfo();
		spot.updateSpay();
		spot.printInfo();

		spot.eat();
		spot.printInfo();

		// Update intel. level
		spot.updateIntelligenceLevel('A');
		spot.printInfo();

		spot.printInfo();
	}
}

// update driver to modify boolean attribute
// print object information before and after the attribute has been changed
// call a method that used the random number 
// print object information again to verify changes were made