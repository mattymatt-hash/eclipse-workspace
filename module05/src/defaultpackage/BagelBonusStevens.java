package defaultpackage;
import java.util.Scanner;
/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jun 13, 2025  
*/
public class BagelBonusStevens {

	 // Constants 
    public static final double LEVEL_ONE = 20.00;
    public static final double LEVEL_TWO = 35.00;
    public static final double LEVEL_THREE = 75.00;
    public static final double LEVEL_FOUR = 150.00;

    // Coupons
    public static final double PERCENT_NONE = 0.0;
    public static final double PERCENT_FIVE = 0.05;
    public static final double PERCENT_SEVEN = 0.07;
    public static final double PERCENT_NINE = 0.09;
    public static final double PERCENT_TWELVE = 0.12;

    // Coffee rewards
    public static final double COFFEE_ONE = 25.00;
    public static final double COFFEE_TWO = 50.00;
    public static final double COFFEE_THREE = 100.00;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double monthlySpent = 0.0;

        System.out.print("monthly amount spent at the Bagel Shop: ");

        if (scanner.hasNextDouble()) {
            monthlySpent = scanner.nextDouble();

            double percent = getCouponPercentage(monthlySpent);
            double discountAmount = percent * monthlySpent;
            int coffeeCups = getCoffeeReward(monthlySpent);

            if (percent == 0) {
                System.out.println("no discount coupon for you.");
            } else {
                System.out.printf("You will receive a discount coupon of $%.2f. (%.1f%% of your previous month's purchase)\n",
                        discountAmount, percent * 100);
            }

            System.out.printf("You have earned %d cup(s) of coffee.\n", coffeeCups);

        } else {
            System.out.println("Error: Please enter a valid number for the amount spent (e.g., 40.00).");
        }

        scanner.close();
    }

    /**
     * Returns discount decimal amount
     */
    public static double getCouponPercentage(double amount) {
        if (amount <= LEVEL_ONE) {
            return PERCENT_NONE;
        }
        if (amount <= LEVEL_TWO) {
            return PERCENT_FIVE;
        }
        if (amount <= LEVEL_THREE) {
            return PERCENT_SEVEN;
        }
        if (amount <= LEVEL_FOUR) {
            return PERCENT_NINE;
        }
        return PERCENT_TWELVE;
    }

    /*
     * Returns your rewards coffee cups
     */
    public static int getCoffeeReward(double amount) {
        if (amount < COFFEE_ONE) {
            return 0;
        }
        if (amount <= COFFEE_TWO) {
            return 1;
        }
        if (amount <= COFFEE_THREE) {
            return 2;
        }
        return 3;
    }
}