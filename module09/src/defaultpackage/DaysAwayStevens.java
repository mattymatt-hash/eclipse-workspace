package defaultpackage;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu  
* CIS171 <yourCRN>  
* Jul 13, 2025  
*/

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Scanner;

public class DaysAwayStevens {

    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        int monthNum = 0;
        int dayOfMonth = 0;

        System.out.println("Let's find out how many days until your next birthday.");

        //Get month
        while (monthNum < 1 || monthNum > 12) {
            System.out.print("Enter your birth month as a number (1–12): ");
            if (scnr.hasNextInt()) {
                monthNum = scnr.nextInt();
                if (monthNum < 1 || monthNum > 12) {
                    System.out.println("Invalid month. Please enter a number from 1 to 12.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scnr.next(); // clear bad input
            }
        }

        //Get and validate day
        while (dayOfMonth < 1 || dayOfMonth > 31) {
            System.out.print("Enter your birth day (1–31): ");
            if (scnr.hasNextInt()) {
                dayOfMonth = scnr.nextInt();
                if (dayOfMonth < 1 || dayOfMonth > 31) {
                    System.out.println("Invalid day. Please enter a number from 1 to 31.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scnr.next(); // clear invalid input
            }
        }

        //construct the birthday date
        LocalDate today = LocalDate.now();
        LocalDate birthday;
        try {
            birthday = LocalDate.of(today.getYear(), monthNum, dayOfMonth);
        } catch (Exception e) {
            System.out.println("Invalid date. This month doesn't have " + dayOfMonth + " days.");
            scnr.close();
            return;
        }

        //Calculate days til birthday
        int daysAway = calculateDaysUntilBirthday(birthday);
        String monthName = birthday.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);

        if (daysAway == 0) {
            System.out.println("Happy Birthday!");
        } else {
            System.out.println("Your next birthday on " + monthName + " " + dayOfMonth + " is in " + daysAway + " day(s).");
        }

        scnr.close();
    }

    
    public static int calculateDaysUntilBirthday(LocalDate birthdayThisYear) {
        LocalDate today = LocalDate.now();

        if (birthdayThisYear.isBefore(today) || birthdayThisYear.equals(today)) {
            birthdayThisYear = birthdayThisYear.plusYears(1);
        }

        return (int) ChronoUnit.DAYS.between(today, birthdayThisYear);
    }
}
