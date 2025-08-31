package player;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 19, 2025  
*/
package player;

public class BasketballPlayer extends Player {
    private double freeThrowPercentage;

    public BasketballPlayer() {
        super();
    }

    public BasketballPlayer(int playerNumber, String lastName, String firstName, String position,
                            String homeTown, String homeState, double freeThrowPercentage) {
        super(playerNumber, lastName, firstName, position, homeTown, homeState);
        this.freeThrowPercentage = freeThrowPercentage;
    }

    public double getFreeThrowPercentage() {
        return freeThrowPercentage;
    }

    public void setFreeThrowPercentage(double freeThrowPercentage) {
        this.freeThrowPercentage = freeThrowPercentage;
    }

    @Override
    public String formatPlayerInformation() {
        return super.formatPlayerInformation() + " | Free Throw %: " + freeThrowPercentage;
    }
}

