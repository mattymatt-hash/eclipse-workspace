package defaultpackage;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* May 31, 2025  
*/
class WidgetOrderStevensTest {
    /**
	 * Test method for {@link defaultpackage.WidgetOrderStevens#calculateSubtotal(int)}.
	 *
	 *Enter the number of widgets you would like to order: 10
      Subtotal: $89.90
      Tax: $5.84
      Shipping: $2.00
      Total amount due for 10 widgets: $97.74
      comments for futre refrence
      PRICE_PER_WIDGET = 8.99;
       TAX_RATE = 0.065;
       SHIPPING_PER_WIDGET = 0.20;
	 *
	 */
	@Test
	void testCalculateSubtotal() {
		assertEquals(89.90, WidgetOrderStevens.calculateSubtotal(10), 0.01);
	}

	/**
	 * Test method for {@link defaultpackage.WidgetOrderStevens#calculateTax(double)}.
	 */
	@Test
	void testCalculateTax() {
		assertEquals(5.84, WidgetOrderStevens.calculateTax(89.90), 0.01);

	}

	/**
	 * Test method for {@link defaultpackage.WidgetOrderStevens#calculateShipping(int)}.
	 */
	@Test
	void testCalculateShipping() {
		assertEquals(2.00, WidgetOrderStevens.calculateShipping(10), 0.01);
	}

}
