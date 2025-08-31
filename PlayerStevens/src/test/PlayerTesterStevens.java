package test;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 19, 2025  
*/
package tester;

import player.*;

public class PlayerTesterStevens {
    public static void main(String[] args) {
        // Basketball players
        BasketballPlayer bp1 = new BasketballPlayer(7, "Curry", "Stephen", "Point Guard", "Akron", "Ohio", 92.1);
        BasketballPlayer bp2 = new BasketballPlayer(34, "Antetokounmpo", "Giannis", "Forward", "Athens", "Greece", 63.5);
        BasketballPlayer bp3 = new BasketballPlayer(0, "Tatum", "Jayson", "Forward", "St. Louis", "Missouri", 85.4);

        // Football players
        FootballPlayer fp1 = new FootballPlayer(22, "Henry", "Derrick", "Running Back", "Yulee", "Florida", 8500);
        FootballPlayer fp2 = new FootballPlayer(26, "Barkley", "Saquon", "Running Back", "Bronx", "New York", 4600);
        FootballPlayer fp3 = new FootballPlayer(28, "Cook", "Dalvin", "Running Back", "Miami", "Florida", 6000);

        // Create rosters
        Roster basketballRoster = new Roster("Golden State Warriors", "Steve Kerr");
        basketballRoster.addToTeam(bp1);
        basketballRoster.addToTeam(bp2);
        basketballRoster.addToTeam(bp3);

        Roster footballRoster = new Roster("New York Giants", "Brian Daboll");
        footballRoster.addToTeam(fp1);
        footballRoster.addToTeam(fp2);
        footballRoster.addToTeam(fp3);

        // Print rosters
        System.out.println(basketballRoster.displayRoster());
        System.out.println();
        System.out.println(footballRoster.displayRoster());
    }
}
