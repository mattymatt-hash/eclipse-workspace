package driver;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 30, 2025  
*/
import model.Blanket;
import model.ElectricBlanket;
import java.util.ArrayList;

public class BlanketDriverStevens {
    public static void main(String[] args) {
        // make 4 blankets
        Blanket b1 = new Blanket("king", "gold", "cashmere"); // $100
        ElectricBlanket eb1 = new ElectricBlanket("king", "red", "cashmere", 5, true); // $105.75
        Blanket b2 = new Blanket("twin", "black", "wool"); // $35
        ElectricBlanket eb2 = new ElectricBlanket("queen", "multi-colored", "cotton", 1, false); // $40

        // Bad input test
        try {
            Blanket badBlanket = new Blanket("twwin", "gray", "wool");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught error like i planned: " + e.getMessage());
        }

        // Add to ArrayList
        ArrayList<Blanket> blankets = new ArrayList<>();
        blankets.add(b1);
        blankets.add(eb1);
        blankets.add(b2);
        blankets.add(eb2);

        // Print blankets
        System.out.println("All Blankets");
        for (Blanket b : blankets) {
            System.out.println(b.featureReport());
        }

        // Filter and print blankets under $100
        System.out.println("\nBlankets under $100");
        for (Blanket b : blankets) {
            if (b.getPrice() < 100.0) {
                System.out.println(b.featureReport());
            }
        }
    }
}