package defaultpackage;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* May 29, 2025  
*/

import java.util.Scanner;

public class TriangleArea {
// control + spacebar
	 public static void main(String[] args) {
	      Scanner scnr = new Scanner(System.in);
			int height;
			int base;
			double triArea;

		    System.out.println("Enter the height of the triangle: ");
			height = scnr.nextInt();
			   System.out.println("Enter the base of the triangle: ");
		    base = scnr.nextInt();

	      /* Your code goes here */
            triArea = (0.5) * base * height;
	      System.out.println("Area: " + triArea);
	   }
	}

