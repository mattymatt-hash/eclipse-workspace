package model;

import java.util.ArrayList;
import java.util.Scanner;

public class SeatReservation {

   // Arraylist for seat reservations
   private ArrayList<Seat> allSeats;
   
   private static int numSeatsReserved = 0;
   
   public SeatReservation() {
       allSeats = new ArrayList<Seat>();
   }
   
   public void makeSeatsEmpty() {
      for (int i = 0; i < allSeats.size(); ++i) {
         allSeats.get(i).makeEmpty();
      }
      numSeatsReserved = 0;
   }

   public void printSeats() {
	   System.out.println("Total seats reserved: " + numSeatsReserved);
	   for (int i = 0; i < allSeats.size(); ++i) {
         System.out.print(i + ": ");
         allSeats.get(i).print();
      }
   }

   public void addSeats(int numSeats) {
      for (int i = 0; i < numSeats; ++i) {
         allSeats.add(new Seat());
      }
   }
   
   public Seat getSeat(int seatNum) {
      return allSeats.get(seatNum);
   }   
   
   public void setSeat(int seatNum, Seat newSeat) {
      allSeats.set(seatNum, newSeat); 
   }

   //DELETE SEAT (empty it)
   public void deleteSeat(int seatNum) {
	      if (seatNum >= 0 && seatNum < allSeats.size()) {
	         Seat seat = allSeats.get(seatNum);
	         if (!seat.isEmpty()) {
	            seat.makeEmpty();
	            numSeatsReserved--; 
	         }
	      }
	   }

   public int getNumSeats() {
      return allSeats.size();
   }

   public void makeSeatReservation(Scanner scnr) {
	      int seatNum;
	      String firstName, lastName;
	      int amountPaid;

	      System.out.print("Enter seat num: ");
	      seatNum = scnr.nextInt();

	      if (seatNum < 0 || seatNum >= allSeats.size()) {
	         System.out.println("Invalid seat number.");
	         return;
	      }

	      if (!allSeats.get(seatNum).isEmpty()) {
	         System.out.println("Seat not empty.");
	         return;
	      }

	      System.out.print("Enter first name: ");
	      firstName = scnr.next();

	      System.out.print("Enter last name: ");
	      lastName = scnr.next();

	      System.out.print("Enter amount paid: ");
	      amountPaid = scnr.nextInt();

	      Seat newSeat = new Seat();
	      newSeat.reserve(firstName, lastName, amountPaid);
	      setSeat(seatNum, newSeat);

	      numSeatsReserved++; //Increment count

	      System.out.println("Completed.");
	   }
	}

 
   // add a method to delete a seat, You will accept 
   // the seatNumber as a parameter so you know
   // what seat to delete.
  
	
	// add a method to make a reservation.
	// It will use a scanner object. The Scanner import has been added for you. 
	//  This will be your method header
	// 	public void makeSeatReservation(Scanner scnr) {
	
	
