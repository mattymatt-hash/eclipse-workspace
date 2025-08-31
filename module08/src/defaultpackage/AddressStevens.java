package defaultpackage;
/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jun 28, 2025  
*/
public class AddressStevens {

	 private String address;
	    private String address2;
	    private String city;
	    private String state;
	    private String postalCode;

	    // constructor
	    public AddressStevens() {
	        this.address = "";
	        this.address2 = null;
	        this.city = "";
	        this.state = "";
	        this.postalCode = "";
	    }

	    // Constructor 
	    public AddressStevens(String address, String address2, String city, String state, String postalCode) {
	        this.address = address;
	        this.address2 = address2;
	        this.city = city;
	        this.state = state;
	        this.postalCode = postalCode;
	    }

	    // Constructor with  address  except address2
	    public AddressStevens(String address, String city, String state, String postalCode) {
	        this.address = address;
	        this.address2 = null;
	        this.city = city;
	        this.state = state;
	        this.postalCode = postalCode;
	    }

	    // Getters
	    public String getAddress() {
	        return address;
	    }

	    public String getAddress2() {
	        return address2;
	    }

	    public String getCity() {
	        return city;
	    }

	    public String getState() {
	        return state;
	    }

	    public String getPostalCode() {
	        return postalCode;
	    }

	    // Setters
	    public void setAddress(String address) {
	        this.address = address;
	    }

	    public void setAddress2(String address2) {
	        this.address2 = address2;
	    }

	    public void setCity(String city) {
	        this.city = city;
	    }

	    public void setState(String state) {
	        this.state = state;
	    }

	    public void setPostalCode(String postalCode) {
	        this.postalCode = postalCode;
	    }

	    // Print method
	    public String print() {
	        StringBuilder sb = new StringBuilder();
	        sb.append(address).append(" ");
	        if (address2 != null && !address2.isEmpty()) {
	            sb.append(address2).append(" ");
	        }
	        sb.append(city).append(", ").append(state).append(" ").append(postalCode);
	        return sb.toString().trim();
	    }
	}
