/*
 * Name: Nicholas Marketta
 * Date: 05/25/2025
 * Purpose: For creating and storing contact information
 */

package contact;

public class Contact {
	private final String contactID;
	private String firstName;
	private String lastName;
	private String number;
	private String address;
	
	// Constructor for storing contact information
	public Contact (String contactID, String firstName, String lastName, String number, String address) {
		/*
		 * Contact ID
		 */
		if(contactID == null || contactID.length() > 10) {
			throw new IllegalArgumentException("Invalid Contact ID");
		}
		else {
			this.contactID = contactID;
		}
		
		/*
		 * First Name
		 */
		// Ensures first name is not null
		if (firstName == null || firstName.isEmpty()) {
			throw new IllegalArgumentException("First name can not be blank");			
		}
		// To prevent first name from exceeding 10 characters
		else if (firstName.length() > 10) {
			throw new IllegalArgumentException("First name must be 10 characters or less");
		}
		else {
			this.firstName = firstName;
		}
		
		/*
		 * Last Name
		 */
		// Ensures last name is not null
		if (lastName == null || lastName.isEmpty()) {
			throw new IllegalArgumentException("Last name can not be blank");
		}
		// To prevent last name from exceeding 10 characters
		else if (lastName.length() > 10) {
			throw new IllegalArgumentException("Last name must be 10 characters or less");
		}
		else {
			this.lastName = lastName;
		}
		
		/*
		 * Number
		 */
		// Ensures number is exactly 10 characters long
		if (number == null || number.isEmpty() || number.length() != 10) {
			throw new IllegalArgumentException("Number must be exactly 10 characters in length");
		}
		else {
			this.number = number;
		}
		
		/*
		 * Address
		 */
		// Ensures address is not null
		if (address == null || address.isEmpty()) {
			throw new IllegalArgumentException("Address can not be blank");
		}
		// To prevent address from exceeding 30 characters
		else if (address.length() > 30) {
			throw new IllegalArgumentException("Address must be 30 characters or less");
		}
		else {
			this.address = address;
		}
		
	}
    
	// Accessors
	public int getContactID() {
		return Integer.valueOf(contactID);
	}
	
	public String getFirstName() {
		return firstName;
	}
	
	public String getLastName() {
		return lastName;
	}
	
	public String getNumber() {
		return number;
	}
	
	public String getAddress() {
		return address;
	}
	
	// Mutators
	public void setFirstName(String firstName) {
		// Ensures first name is not null
		if (firstName == null || firstName.isEmpty()) {
			throw new IllegalArgumentException("First name can not be blank");			
		}
		// To prevent first name from exceeding 10 characters
		else if (firstName.length() > 10) {
			throw new IllegalArgumentException("First name must be 10 characters or less");
		}
		else {
			this.firstName = firstName;
		}
	}
	
	public void setLastName(String lastName) {
		// Ensures last name is not null
		if (lastName == null || lastName.isEmpty()) {
			throw new IllegalArgumentException("Last name can not be blank");
		}
		// To prevent last name from exceeding 10 characters
		else if (lastName.length() > 10) {
			throw new IllegalArgumentException("Last name must be 10 characters or less");
		}
		else {
			this.lastName = lastName;
		}
	}
	
	public void setNumber(String number) {
		// Ensures number is exactly 10 characters long
		if (number == null || number.isEmpty() || number.length() != 10) {
			throw new IllegalArgumentException("Number must be exactly 10 characters in length");
		}
		else {
			this.number = number;
		}
	}
	
	public void setAddress(String address) {
		// Ensures address is not null
		if (address == null || address.isEmpty()) {
			throw new IllegalArgumentException("Address can not be blank");
		}
		// To prevent address from exceeding 30 characters
		else if (address.length() > 30) {
			throw new IllegalArgumentException("Address must be 30 characters or less");
		}
		else {
			this.address = address;
		}
	}
}
