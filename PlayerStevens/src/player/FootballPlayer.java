package player;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 19, 2025  
*/
package player;

public class FootballPlayer extends Player {
    private int careerRushingYards;

    public FootballPlayer() {
        super();
    }

    public FootballPlayer(int playerNumber, String lastName, String firstName, String position,
                          String homeTown, String homeState, int careerRushingYards) {
        super(playerNumber, lastName, firstName, position, homeTown, homeState);
        this.careerRushingYards = careerRushingYards;
    }

    public int getCareerRushingYards() {
        return careerRushingYards;
    }

    public void setCareerRushingYards(int careerRushingYards) {
        this.careerRushingYards = careerRushingYards;
    }

    @Override
    public String formatPlayerInformation() {
        return super.formatPlayerInformation() + " | Rushing Yards: " + careerRushingYards;
    }
}

