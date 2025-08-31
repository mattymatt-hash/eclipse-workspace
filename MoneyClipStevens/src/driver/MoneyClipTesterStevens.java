package driver;
import java.time.LocalDate;

import cards.Card;
import cards.EmployeeBadge;
import cards.GymMembership;
import cards.StudentAccess;
import moneyclip.MoneyClip;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 17, 2025  
*/

public class MoneyClipTesterStevens {
    public static void main(String[] args) {
        // card maker
        GymMembership g1 = new GymMembership("Ted", "11231222");
        EmployeeBadge e1 = new EmployeeBadge("Fred", "TD1245");
        StudentAccess s1 = new StudentAccess("Kelli", "1SW891", LocalDate.of(2000, 3, 3));
        StudentAccess s2 = new StudentAccess("Hank", "5YHF8", LocalDate.of(2027, 6, 13));
        GymMembership g2 = new GymMembership("Lisa", "99887766");
        EmployeeBadge e2 = new EmployeeBadge("Anna", "ZXCV123");

        // Mc 1
        MoneyClip clip1 = new MoneyClip(g1, e1);
        System.out.println(clip1.displayContents());

        // mc2
        MoneyClip clip2 = new MoneyClip();
        clip2.addCard(s1);
        clip2.addCard(s2);
        System.out.println(clip2.displayContents());

        // mc3
        MoneyClip clip3 = new MoneyClip();
        clip3.addCard(g2);
        clip3.addCard(e2);
        System.out.println(clip3.displayContents());

        // test
        System.out.println(s1.format());
        System.out.println("Is it expired: " + s1.isExpired());
        System.out.println(s2.format());
        System.out.println("Is it expired: " + s2.isExpired());

        // = test
        EmployeeBadge me = new EmployeeBadge("Kelli", "1QIEJWU");
        EmployeeBadge friend = new EmployeeBadge("Kelli", "1QIEJWU");
        System.out.println(me.equals(friend)); // should print true
    }
}
