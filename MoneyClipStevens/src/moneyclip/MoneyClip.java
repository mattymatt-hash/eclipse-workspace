package moneyclip;
import cards.Card;
import cards.EmployeeBadge;
import cards.GymMembership;
import cards.StudentAccess;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 17, 2025  
*/
public class MoneyClip {
    private Card slot1;
    private Card slot2;

    public MoneyClip() {
        super(); // calls Object constructor
    }

    public MoneyClip(Card slot1, Card slot2) {
        this.slot1 = slot1;
        this.slot2 = slot2;
    }

    public Card getSlot1() {
        return slot1;
    }

    public void setSlot1(Card slot1) {
        this.slot1 = slot1;
    }

    public Card getSlot2() {
        return slot2;
    }

    public void setSlot2(Card slot2) {
        this.slot2 = slot2;
    }

    public void addCard(Card newCard) {
        if (slot1 == null) {
            slot1 = newCard;
        } else if (slot2 == null) {
            slot2 = newCard;
        }
    }

    public String displayContents() {
        return "Slot 1: " + slot1.format() + " | Slot 2: " + slot2.format();
    }
}

