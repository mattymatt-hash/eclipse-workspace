package defaultpackage;
import java.util.Random;
import java.util.Scanner;


* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jun 6, 2025  
*/
public class Practice_Random_Numbers {

	public static void main(String[] args) {
		  Scanner scanner = new Scanner(System.in);
	        Random rand = new Random();

	        // Ask how many random numbers to generate
	        System.out.print("How many random numbers would you like to see? ");
	        int count = scanner.nextInt();

	        // Ask for lowest and highest number
	        System.out.print("Enter the lowest number: ");
	        int low = scanner.nextInt();

	        System.out.print("Enter the highest number: ");
	        int high = scanner.nextInt();

	        // Ensure low is less than high
	        if (low > high) {
	            System.out.println("Lowest number must be less than or equal to the highest number.");
	            return;
	        }

	        // Generate and print random numbers
	        System.out.println("Random numbers:");
	        for (int i = 0; i < count; i++) {
	            int randomNum = rand.nextInt(high - low + 1) + low;
	            System.out.println(randomNum);
	        }

	        scanner.close();

	}

}
