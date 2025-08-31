package player;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 19, 2025  
*/
package player;

public class Player {
    private int playerNumber;
    private String lastName;
    private String firstName;
    private String position;
    private String homeTown;
    private String homeState;

    // Default Constructor
    public Player() {
        // Empty
    }

    // Non-default Constructor
    public Player(int playerNumber, String lastName, String firstName, String position, String homeTown, String homeState) {
        if (playerNumber <= 0 || firstName == null || firstName.isEmpty() || lastName == null || lastName.isEmpty()) {
            throw new IllegalArgumentException("Invalid input for player");
        }

        this.playerNumber = playerNumber;
        this.lastName = lastName;
        this.firstName = firstName;
        this.position = position;
        this.homeTown = homeTown;
        this.homeState = homeState;
    }

    // Getters and Setters
    public int getPlayerNumber() { return playerNumber; }
    public void setPlayerNumber(int playerNumber) { this.playerNumber = playerNumber; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) {
        this.lastName = (lastName == null || lastName.isEmpty()) ? null : lastName;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) {
        this.firstName = (firstName == null || firstName.isEmpty()) ? null : firstName;
    }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public String getHomeTown() { return homeTown; }
    public void setHomeTown(String homeTown) { this.homeTown = homeTown; }

    public String getHomeState() { return homeState; }
    public void setHomeState(String homeState) { this.homeState = homeState; }

    // toString
    @Override
    public String toString() {
        return formatPlayerInformation();
    }

    // formatPlayerInformation
    public String formatPlayerInformation() {
        return "#" + playerNumber + ": " + lastName + ", " + firstName + ", " + position +
               " - " + homeTown + ", " + homeState;
    }
}

