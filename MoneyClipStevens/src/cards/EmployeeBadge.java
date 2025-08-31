package cards;
/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 17, 2025  
*/
public class EmployeeBadge extends Card {
    private String badgeNumber;

    public EmployeeBadge() {
        super();
    }

    public EmployeeBadge(String name, String badgeNumber) {
        super(name);
        this.badgeNumber = badgeNumber;
    }

    public String getBadgeNumber() {
        return badgeNumber;
    }

    public void setBadgeNumber(String badgeNumber) {
        this.badgeNumber = badgeNumber;
    }

    
    public String format() {
        return super.format() + ", Badge Number: " + badgeNumber;
    }


    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        EmployeeBadge that = (EmployeeBadge) obj;
        return badgeNumber.equals(that.badgeNumber);
    }

  
    public int hashCode() {
        return super.hashCode() + badgeNumber.hashCode();
    }
}

