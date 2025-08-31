package player;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 19, 2025  
*/
package player;

import java.util.ArrayList;

public class Roster {
    private String teamName;
    private String coach;
    private ArrayList<Player> teamList;

    // Default constructor
    public Roster() {
        this.teamName = "";
        this.coach = "";
        this.teamList = new ArrayList<>();
    }

    // Non-default constructor with validation
    public Roster(String teamName, String coach) {
        if (teamName == null || teamName.isEmpty() || coach == null || coach.isEmpty()) {
            throw new IllegalArgumentException("Team name and coach cannot be null or empty.");
        }

        this.teamName = teamName;
        this.coach = coach;
        this.teamList = new ArrayList<>();
    }

    // Getters and Setters
    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        if (teamName != null && !teamName.isEmpty()) {
            this.teamName = teamName;
        }
    }

    public String getCoach() {
        return coach;
    }

    public void setCoach(String coach) {
        if (coach != null && !coach.isEmpty()) {
            this.coach = coach;
        }
    }

    public ArrayList<Player> getTeamList() {
        return teamList;
    }

    // Add player to the team (polymorphic)
    public void addToTeam(Player p) {
        if (p != null) {
            teamList.add(p);
        }
    }

    // Display team roster
    public String displayRoster() {
        StringBuilder sb = new StringBuilder();
        sb.append(teamName).append(" - Coached by ").append(coach).append("\n\n");

        for (Player p : teamList) {
            sb.append(p.formatPlayerInformation()).append("\n");
        }

        return sb.toString();
    }

    @Override
    public String toString() {
        return displayRoster();
    }
}
