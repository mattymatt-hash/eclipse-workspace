package default_package;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jun 23, 2025  
*/
class MentalAnguishWarsTest {

	@Test
    public void testRectangleArea() {
        assertEquals(20.0, MentalAnguishWars.rectangleArea(4.0, 5.0), 0.01);
        assertEquals(0.0, MentalAnguishWars.rectangleArea(0.0, 10.0), 0.01);
    }

    @Test
    public void testCircleArea() {
        assertEquals(Math.PI * 2 * 2, MentalAnguishWars.circleArea(2.0), 0.01);
        assertEquals(0.0, MentalAnguishWars.circleArea(0.0), 0.01);
    }

    @Test
    public void testTriangleArea() {
        assertEquals(10.0, MentalAnguishWars.triangleArea(4.0, 5.0), 0.01);
        assertEquals(0.0, MentalAnguishWars.triangleArea(0.0, 100.0), 0.01);
    }

    @Test
    public void testEvaluateAnswer() {
        assertTrue(MentalAnguishWars.evaluateAnswer(" Tesla ", "tesla"));
        assertFalse(MentalAnguishWars.evaluateAnswer("SpaceX", "Tesla"));
    }
}