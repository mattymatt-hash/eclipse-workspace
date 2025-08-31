package defaultpackage;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* May 31, 2025  
*/
public class CalenderOrderStevens {

	 // tax rate
    public static final double DEFAULT_TAX_RATE = 0.07;

    // #1
     public static double computeOrderTotal(double price, double taxRate) {
         return price + (price * DEFAULT_TAX_RATE);
    }

       // #2
        public static double computeOrderTotal(double price, double taxRate, int quantity) {
         double subtotal = price * quantity;
          return subtotal + (subtotal * DEFAULT_TAX_RATE);
    }

    // #3
      public static double computeOrderTotal(double price, double taxRate, int quantity, double couponValue) {
          double subtotal = price * quantity;
           double discount = subtotal * couponValue;
            double discountedSubtotal = subtotal - discount;
             return discountedSubtotal + (discountedSubtotal * DEFAULT_TAX_RATE);
    }
	
	public static void main(String[] args) {
		   // Tests
        double total1 = computeOrderTotal(11.99, 0.07);
          double total2 = computeOrderTotal(11.99, 0.07, 3);
            double total3 = computeOrderTotal(11.99, 0.07, 3, 0.1);

      
        System.out.printf("computeOrderTotal(11.99, 0.07) = %.2f\n", total1);      // 12.83
         System.out.printf("computeOrderTotal(11.99, 0.07, 3) = %.2f\n", total2);    // 38.49
          System.out.printf("computeOrderTotal(11.99, 0.07, 3, 0.1) = %.2f\n", total3); // 34.64
		

	}

}
