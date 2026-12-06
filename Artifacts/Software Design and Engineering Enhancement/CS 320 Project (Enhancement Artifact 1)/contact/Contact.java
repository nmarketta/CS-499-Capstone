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

	// UPDATE Added Constants for maximum character lengths to maintain validation limits
	private static final int maxContactIDLength = 10;
	private static final int maxNameLength = 10;
	private static final int maxNumberLength = 10;
	private static final int maxAddressLength = 30;
	
	// Constructor for creating and storing contact information
	// UPDATE Validates contact information to ensure invalid information cannot be assigned during creation
	public Contact (String contactID, String firstName, String lastName, String number, String address) {
		// UPDATE Added validation methods for contactID, firstName, lastName, number, and address to avoid duplicate validation logic in the mutators
		this.contactID = validateContactID(contactID);
		this.firstName = validateName(firstName, "First name");
		this.lastName = validateName(lastName, "Last name");
		this.number = validateNumber(number);
		this.address = validateAddress(address);
	}
	// UPDATE Contact ID validation method
	private String validateContactID(String contactID) {
		// Ensures contact ID is not null, not blank, and remains within 10 characters maximum
		if(contactID == null || contactID.isBlank() || contactID.length() > maxContactIDLength) {
			throw new IllegalArgumentException("Invalid Contact ID");
		}
		return contactID;
	}
		
	// UPDATE Name validation method
	private String validateName(String name, String fieldName) {
		// Ensures name is not null or blank
		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException(fieldName + " can not be blank");			
		}
		// To prevent name from exceeding the maximum length
		if (name.length() > maxNameLength) {
			throw new IllegalArgumentException(fieldName + " must be " + maxNameLength + " characters or less");
		}
		return name;
	}
	
	// UPDATE Phone number validation method
	private String validateNumber(String number) {
		// Ensures number is exactly 10 characters long and only accepts digits
		if (number == null || !number.matches("\\d{" + maxNumberLength + "}")) {
			throw new IllegalArgumentException("Number must be exactly " + maxNumberLength + " digits in length");
		}
		return number;
	}
		
	// UPDATE Address validation method
	private String validateAddress(String address) {
		//Ensures address is not null
		if (address == null || address.isBlank()) {
			throw new IllegalArgumentException("Address can not be blank");
		}
		//To prevent address from exceeding 30 characters
		if (address.length() > maxAddressLength) {
			throw new IllegalArgumentException("Address must be " + maxAddressLength + " characters or less");
		}
		return address;
	}
    
	// Accessors
	// UPDATE Changed getContactID() to return a String instead of an int to match the data type of contactID
	public String getContactID() {
		return contactID;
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
	// UPDATE Added validation methods for firstName, lastName, number, and address to avoid repetitive logic in the mutators
	public void setFirstName(String firstName) {
		this.firstName = validateName(firstName, "First name");
	}
	
	public void setLastName(String lastName) {
		this.lastName = validateName(lastName, "Last name");
	}
	
	public void setNumber(String number) {
		this.number = validateNumber(number);
	}
	
	public void setAddress(String address) {
		this.address = validateAddress(address);
	}
}
