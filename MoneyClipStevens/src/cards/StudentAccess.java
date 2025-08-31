/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jul 17, 2025  
*/
package cards;


import java.time.LocalDate;

public class StudentAccess extends Card {
    private String studentNumber;
    private LocalDate expirationDate;

    public StudentAccess() {
        super();
    }

    public StudentAccess(String name, String studentNumber, LocalDate expirationDate) {
        super(name);
        this.studentNumber = studentNumber;
        this.expirationDate = expirationDate;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = expirationDate;
    }

    @Override
    public boolean isExpired() {
        LocalDate currentDate = LocalDate.now();
        return expirationDate.isBefore(currentDate);
    }

    @Override
    public String format() {
        return super.format() + ", Student Number: " + studentNumber + ", ExpirationDate: " + expirationDate;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        StudentAccess that = (StudentAccess) obj;
        return studentNumber.equals(that.studentNumber) && expirationDate.equals(that.expirationDate);
    }

    @Override
    public int hashCode() {
        return super.hashCode() + studentNumber.hashCode() + expirationDate.hashCode();
    }
}
