package defaultpackage;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* May 31, 2025  
*/
public class CompoundInterestStevens {

	//method
	public static double computeBalance(double initialDeposit, double annualInterestRate, int years) {
        double base = 1 + annualInterestRate;
         double exponent = Math.pow(base, years);
           double futureValue = initialDeposit * exponent;
        return futureValue;
    }
	
		public static void main(String[] args) {
		  System.out.printf("Your total is $%.2f", computeBalance(10000, .045, 13));
		// should be  $17721.96
		    System.out.printf("\nYour total is $%.2f", computeBalance(20000, .03, 15));
		  // should be  $31159.35
		      System.out.printf("\nYour total is $%.2f", computeBalance(30000, .01, 20));
		     // should be  $36605.70
		}

}
