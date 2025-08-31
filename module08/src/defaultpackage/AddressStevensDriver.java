package defaultpackage;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jun 28, 2025  
*/
public class AddressStevensDriver {

	public static void main(String[] args) {
		System.out.println("=== Testing Address Class ===");

        // Test default constructor
        AddressStevens address1 = new AddressStevens();
        System.out.println("\nDefault constructor:");
        System.out.println("address1: " + address1.print());

        // Test constructor with all fields (no address2)
        AddressStevens address2 = new AddressStevens("123 Main Street", "Des Moines", "IA", "50321");
        System.out.println("\nConstructor without address2:");
        System.out.println("address2: " + address2.print());

        // Test constructor with all fields including address2
        AddressStevens address3 = new AddressStevens("456 Elm Street", "Apt 7B", "Chicago", "IL", "60614");
        System.out.println("\nConstructor with address2:");
        System.out.println("address3: " + address3.print());

        // Now test the setters (address1 was empty, we'll use it to test setters)
        address1.setAddress("789 Oak Avenue");
        address1.setAddress2("Unit 10");
        address1.setCity("Phoenix");
        address1.setState("AZ");
        address1.setPostalCode("85001");

        System.out.println("\nAfter setting values using setters:");
        System.out.println("address1: " + address1.print());

        // Test the getters
        System.out.println("\nTesting getters for address1:");
        System.out.println("Address: " + address1.getAddress());
        System.out.println("Address2: " + address1.getAddress2());
        System.out.println("City: " + address1.getCity());
        System.out.println("State: " + address1.getState());
        System.out.println("Postal Code: " + address1.getPostalCode());

        // Additional mutation
        address3.setAddress2("");
        System.out.println("\nSet address2 to empty string on address3:");
        System.out.println("address3: " + address3.print());

        // Additional mutation
        address2.setAddress2("Suite 200");
        System.out.println("\nSet address2 for address2:");
        System.out.println("address2: " + address2.print());

        System.out.println("\n=== Address class testing complete ===");

        // Note: Constructors internally call setters if implemented that way
        // In this class, setters are not used inside constructors,
        // so each setter was explicitly tested above
    }
}