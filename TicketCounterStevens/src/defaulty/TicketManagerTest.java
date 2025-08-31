package defaulty;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 28, 2025  
*/

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TicketManagerTest {

    @Test
    public void testValidPurchase() {
        TicketManager tm = new TicketManager();
        assertTrue(tm.attemptPurchase(3));
        assertEquals(25, tm.getRemainingTickets());
        assertEquals(1, tm.getBuyerCount());
    }

    @Test
    public void testPurchaseTooManyTickets() {
        TicketManager tm = new TicketManager();
        assertThrows(IllegalArgumentException.class, () -> {
            tm.attemptPurchase(5);
        });
    }

    @Test
    public void testOverPurchaseBeyondRemaining() {
        TicketManager tm = new TicketManager();
        tm.attemptPurchase(26);
        assertFalse(tm.attemptPurchase(3));
        assertEquals(2, tm.getRemainingTickets());
    }

    @Test
    public void testExactTicketSellOut() {
        TicketManager tm = new TicketManager();
        int remaining = tm.getRemainingTickets();
        while (remaining > 0) {
            int buy = Math.min(4, remaining);
            tm.attemptPurchase(buy);
            remaining -= buy;
        }
        assertEquals(0, tm.getRemainingTickets());
    }
}