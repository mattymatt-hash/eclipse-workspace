package defaulty;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 28, 2025  
*/
public class TicketManager {

	private int remainingTickets = 28;
    private int buyerCount = 0;

    public int getRemainingTickets() {
        return remainingTickets;
    }

    public int getBuyerCount() {
        return buyerCount;
    }

    public boolean attemptPurchase(int numTickets) {
        if (numTickets < 1 || numTickets > 4) {
            throw new IllegalArgumentException("You must buy between 1 and 4 tickets.");
        }
        if (numTickets > remainingTickets) {
            return false;
        }
        remainingTickets -= numTickets;
        buyerCount++;
        return true;
    }
}