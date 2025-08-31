package cards;
/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 17, 2025  
*/
public class GymMembership extends Card {
    private String cardNumber;

    public GymMembership() {
        super();
    }

    public GymMembership(String name, String cardNumber) {
        super(name);
        this.cardNumber = cardNumber;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

  
    public String format() {
        return super.format() + ", Card Number: " + cardNumber;
    }

  
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        GymMembership that = (GymMembership) obj;
        return cardNumber.equals(that.cardNumber);
    }

  
    public int hashCode() {
        return super.hashCode() + cardNumber.hashCode();
    }
}
