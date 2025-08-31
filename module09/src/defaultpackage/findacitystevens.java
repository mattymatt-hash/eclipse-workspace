package defaultpackage;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 8, 2025  
*/
import java.util.InputMismatchException;
import java.util.Scanner;

public class findacitystevens {
    public static void main(String[] args) {
        
    	/**
    	 * params
    	 * 
    	 */
        String[] cities = {
            "New York", "Los Angeles", "Chicago", "Houston", "Phoenix",
            "Philadelphia", "San Antonio", "San Diego", "Dallas", "San Jose"
        };

        Scanner scanner = new Scanner(System.in);

      
        for (int i = 1; i <= 3; i++) {
            try {
                System.out.print("Enter a number from 1 to 10 to select a city: ");
                int index = scanner.nextInt();
                // Subtract 1 to match array index (0–9)
                System.out.println("You selected: " + cities[index - 1]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Error: You entered a number outside the valid range (1-10).");
            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid input. Please enter an integer between 1 and 10.");
                scanner.nextLine(); // Clear the invalid input from buffer
            } catch (Exception e) {
                System.out.println("Unknown Error: " + e);
            }
        }

        scanner.close();
    }
}
