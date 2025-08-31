package driver;

import java.util.Scanner;

import model.Seat;
import model.SeatReservation;

public class ReservationDriver {

	 // Main method to use SeatReservation methods
	   public static void main (String [] args) {
	      Scanner scnr = new Scanner(System.in);
	      String usrInput = "";
	      String firstName, lastName;
	      int amountPaid;
	      int seatNum;
	      Seat newSeat;
	      SeatReservation ezReservations = new SeatReservation();

	      // Add 5 seat objects
	      ezReservations.addSeats(5);

	      // Make all seats empty
	      ezReservations.makeSeatsEmpty();

	      while (!usrInput.equals("q")) {
	         System.out.println();
	         System.out.println("p(print), r(reserve), d(delete), q(quit)");
	         System.out.print("Enter command (p/r/d/q): ");
	         usrInput = scnr.next() ;

	         // Print seats
	         if (usrInput.equals("p")) { 
	            ezReservations.printSeats();
	         }
	         
	         // Reserve a seat
	         else if (usrInput.equals("r")) {
	            System.out.print("Enter seat num: ");
	            seatNum = scnr.nextInt();

	            if ( !(ezReservations.getSeat(seatNum).isEmpty()) ) {
	               System.out.println("Seat not empty.");
	            }
	            else {
	               System.out.print("Enter first name: ");
	               firstName = scnr.next();
	               System.out.print("Enter last name: ");
	               lastName = scnr.next();
	               System.out.print("Enter amount paid: ");
	               amountPaid = scnr.nextInt();

	               // Create new Seat object and add to the reservations
	               newSeat = new Seat();
	               newSeat.reserve(firstName, lastName, amountPaid); 
	               ezReservations.setSeat(seatNum, newSeat); 

	               System.out.println("Completed.");
	            }
	         }
	         // FIXME: Add option to delete reservations
	         else if (usrInput.equals("d")) {
	        	   System.out.print("Enter seat number to delete: ");
	        	   seatNum = scnr.nextInt();

	        	   if (seatNum < 0 || seatNum >= ezReservations.getNumSeats()) {
	        	      System.out.println("Invalid seat number.");
	        	   } 
	        	   else if (ezReservations.getSeat(seatNum).isEmpty()) {
	        	      System.out.println("Seat is already empty.");
	        	   } 
	        	   else {
	        	      ezReservations.deleteSeat(seatNum);
	        	      System.out.println("Seat " + seatNum + " has been deleted (emptied).");
	        	   }
	        	}
	         else if (usrInput.equals("q")) { // Quit
	            System.out.println("Quitting.");
	         }
	         
	         else {
	            System.out.println("Invalid command.");
	         }
	      }
	   }
}


 
