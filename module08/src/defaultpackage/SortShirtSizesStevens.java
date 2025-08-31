package defaultpackage;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.URL;
import java.util.Scanner;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jun 28, 2025  
*/
public class SortShirtSizesStevens {

	public static void main(String[] args) {
		 String url = "https://bbmedia.dmacc.edu/CIS/CIS171/shirtsizes.txt";

	        try (
	            Scanner input = new Scanner(new URL(url).openStream());
	            PrintWriter smallOut = new PrintWriter("smallshirts.txt");
	            PrintWriter mediumOut = new PrintWriter("mediumshirts.txt");
	            PrintWriter largeOut = new PrintWriter("largeshirts.txt");
	            PrintWriter xlOut = new PrintWriter("extralargeshirts.txt");
	        ) {
	            while (input.hasNextLine()) {
	                String line = input.nextLine().trim();
	                String[] parts = line.split(",", 3); // size, first, last

	                if (parts.length == 3) {
	                    String size = parts[0].toUpperCase();
	                    String name = (parts[1] + " " + parts[2]).replace(",", ""); // Extra credit: remove commas

	                    switch (size) {
	                        case "S":
	                            smallOut.println(name);
	                            break;
	                        case "M":
	                            mediumOut.println(name);
	                            break;
	                        case "L":
	                            largeOut.println(name);
	                            break;
	                        case "XL":
	                            xlOut.println(name);
	                            break;
	                        default:
	                            System.out.println("Unknown size: " + size);
	                    }
	                }
	            }

	            System.out.println("Shirt orders sorted successfully.");

	        } catch (IOException e) {
	            System.out.println(url + " is not available.");
	        }
	    }
	}