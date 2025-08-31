/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* May 29, 2025  
*/
package defaultpackage;


import java.util.Scanner;

public class BestPracticesStevens {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        System.out.println("Best Practices\n");
	        System.out.print("Enter length of side A: ");
	        double sideA = scanner.nextDouble();

	        System.out.print("Enter length of side B: ");
	        double sideB = scanner.nextDouble();

	        System.out.print("Enter length of side C: ");
	        double sideC = scanner.nextDouble();

	        // Calc.semi-perimeter
	        double s = (sideA + sideB + sideC) / 2;

	        // Formula:area = sqrt(s*(s-a)*(s-b)*(s-c))
	        double area = Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));

	        //Math.max determines longest side
	        double longestSide = Math.max(sideA, Math.max(sideB, sideC));

	        //formatted output
	        System.out.printf("\nTriangle area is: %.2f square units\n", area);
	        System.out.println("Longest side of triangle: " + longestSide + " units.");

	    
	    }
	}
		

	