package defaultpackage;

import java.util.Scanner;

/**
 * Matthew Stevens - Mastevens4@dmacc.edu CIS171 <yourCRN> May 31, 2025
 */

public class WidgetOrderStevens {

	// Constants. These never change no matter how many times we run the code
	public static final double PRICE_PER_WIDGET = 8.99;
	public static final double TAX_RATE = 0.065;
	public static final double SHIPPING_PER_WIDGET = 0.20;

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		// Input. this is what the user will put in to the program.
		System.out.print("Enter the number of widgets you would like to order: ");
		int quantity = scanner.nextInt();

		// Processing. what the program is doing
		double subtotal = calculateSubtotal(quantity);
		double tax = calculateTax(subtotal);
		double shipping = calculateShipping(quantity);
		double total = subtotal + tax + shipping;

		// Output. these are the results of our program that get put out.
		System.out.printf("Subtotal: $%.2f%n", subtotal);
		System.out.printf("Tax: $%.2f%n", tax);
		System.out.printf("Shipping: $%.2f%n", shipping);
		System.out.printf("Total amount due for %d widgets: $%.2f%n", quantity, total);

		// not an issue with small programs but good practice beacause this is important
		// more and more as the programs get bigger
		scanner.close();
	}

	// Calculates subtotal
	public static double calculateSubtotal(int quantity) {
		return quantity * PRICE_PER_WIDGET;
	}

	// Calculates tax based on subtotal
	public static double calculateTax(double subtotal) {
		return subtotal * TAX_RATE;
	}

	// Calculates shipping cost
	public static double calculateShipping(int quantity) {
		return quantity * SHIPPING_PER_WIDGET;
	}
}
