package defaulty;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 28, 2025  
*/
import java.util.Scanner;

public class TicketCounterStevens {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TicketManager manager = new TicketManager();

        System.out.println("Welcome to the Concert Ticket Pre-Sale!");

        while (manager.getRemainingTickets() > 0) {
            try {
                System.out.print("Enter number of tickets to purchase (1-4): ");
                int numTickets = Integer.parseInt(scanner.nextLine());

                if (manager.attemptPurchase(numTickets)) {
                    System.out.println("Purchase successful. Tickets remaining: " + manager.getRemainingTickets());
                } else {
                    System.out.println("Not enough tickets remaining. Try a smaller number.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.println("Tickets sold out! Total buyers: " + manager.getBuyerCount());
    }
}