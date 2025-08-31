package tester;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 19, 2025  
*/
package tester;

import player.BasketballPlayer;
import player.FootballPlayer;

public class PlayerTesterStevens {
    public static void main(String[] args) {
        BasketballPlayer bp1 = new BasketballPlayer(7, "Curry", "Stephen", "Point Guard", "Akron", "Ohio", 92.1);
        BasketballPlayer bp2 = new BasketballPlayer(34, "Antetokounmpo", "Giannis", "Forward", "Athens", "Greece", 63.5);
        BasketballPlayer bp3 = new BasketballPlayer(0, "Tatum", "Jayson", "Forward", "St. Louis", "Missouri", 85.4);

        FootballPlayer fp1 = new FootballPlayer(22, "Henry", "Derrick", "Running Back", "Yulee", "Florida", 8500);
        FootballPlayer fp2 = new FootballPlayer(26, "Barkley", "Saquon", "Running Back", "Bronx", "New York", 4600);
        FootballPlayer fp3 = new FootballPlayer(28, "Cook", "Dalvin", "Running Back", "Miami", "Florida", 6000);

        System.out.println(bp1.formatPlayerInformation());
        System.out.println(bp2.formatPlayerInformation());
        System.out.println(bp3.formatPlayerInformation());
        System.out.println();
        System.out.println(fp1.formatPlayerInformation());
        System.out.println(fp2.formatPlayerInformation());
        System.out.println(fp3.formatPlayerInformation());
    }
}
