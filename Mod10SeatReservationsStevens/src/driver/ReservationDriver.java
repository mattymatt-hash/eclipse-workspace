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
	         else if (usrInput.equals("r")) {
	        	    ezReservations.makeSeatReservation(scnr); 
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


 
