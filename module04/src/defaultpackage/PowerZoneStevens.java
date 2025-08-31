package defaultpackage;
import javax.swing.JOptionPane;
import java.util.Random;

  
//Matthew Stevens - Mastevens4@dmacc.edu 
// CIS171 <yourCRN>
// Jun 6, 2025  

public class PowerZoneStevens {
    public static void main(String[] args) {
        // Input id 6 characters
       //string rawid instead of var like in the video
    	String rawId = JOptionPane.showInputDialog("What is your 6 digit member Identification number?");
        rawId = rawId.toUpperCase();

        // format ID  add a '-'
        String formattedId = rawId.substring(0, 2) + "-" + rawId.substring(2, 5) + "-" + rawId.substring(5);

        // Input message in mins
        String minuteInput = JOptionPane.showInputDialog("Enter the number of minutes for your massage:");
        int totalMinutes = Integer.parseInt(minuteInput);

        // change mins into hours and mins
        int hours = totalMinutes / 60;
        int minutes = totalMinutes % 60;

        //rng 4 digit code 1000 - 9999
        Random rand = new Random();
        int secretCode = rand.nextInt(9000) + 1000;

        // output message
        String output = "Access granted, open sesame. or something like that. this dialog stuff is kinda badass\n"
                      + "Member ID: " + formattedId + "\n"
                      + "Massage Duration: " + hours + " hour(s) " + minutes + " minute(s)\n"
                      + "Your Secret Code: " + secretCode;

        //show final message
        JOptionPane.showMessageDialog(null, output);
    }
}