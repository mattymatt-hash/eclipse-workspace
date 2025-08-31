package defaultpackage;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BagelBonusStevensTest {
	  /*
     *this is my test file
     * the first tests are for no coupon and different coupon percents
     */
    @Test
    public void testCouponAtLowEnd_NoCoupon() {
        assertEquals(0.0, BagelBonusStevens.getCouponPercentage(10.00));
    }

    @Test
    public void testCouponAtEdge_5Percent() {
        assertEquals(0.05, BagelBonusStevens.getCouponPercentage(20.01));
    }

    @Test
    public void testCouponMid_5Percent() {
        assertEquals(0.05, BagelBonusStevens.getCouponPercentage(35.00));
    }

    @Test
    public void testCoupon_7Percent() {
        assertEquals(0.07, BagelBonusStevens.getCouponPercentage(35.01));
    }

    @Test
    public void testCoupon_9Percent() {
        assertEquals(0.09, BagelBonusStevens.getCouponPercentage(75.01));
    }

    @Test
    public void testCoupon_12Percent() {
        assertEquals(0.12, BagelBonusStevens.getCouponPercentage(151.00));
    }
    /*
     * these tests are for the coffee reward amount output
     */
    @Test
    public void testCoffeeReward_None() {
        assertEquals(0, BagelBonusStevens.getCoffeeReward(20.00));
    }

    @Test
    public void testCoffeeReward_1Cup() {
        assertEquals(1, BagelBonusStevens.getCoffeeReward(30.00));
    }

    @Test
    public void testCoffeeReward_2Cups() {
        assertEquals(2, BagelBonusStevens.getCoffeeReward(75.00));
    }

    @Test
    public void testCoffeeReward_3Cups() {
        assertEquals(3, BagelBonusStevens.getCoffeeReward(150.01));
    }
}