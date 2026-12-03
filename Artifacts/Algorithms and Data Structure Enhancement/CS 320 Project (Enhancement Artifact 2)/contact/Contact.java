/*
 * Name: Nicholas Marketta
 * Date: 05/25/2025 (Updated: 11/14/2026)
 * Purpose: For creating and storing contact information
 */

package contact;

public class Contact {
	private final String contactID;
	private String firstName;
	private String lastName;
	private String number;
	private String address;

	//Constants for maximum character lengths
	private static final int maxContactIDLength = 10;
	private static final int maxNameLength = 10;
	private static final int maxNumberLength = 10;
	private static final int maxAddressLength = 30;
	
	//Constructor for storing contact information
	public Contact (String contactID, String firstName, String lastName, String number, String address) {
		
		this.contactID = validateContactID(contactID);
		this.firstName = validateName(firstName, "First name");
		this.lastName = validateName(lastName, "Last name");
		this.number = validateNumber(number);
		this.address = validateAddress(address);
	}
	//Contact ID validation method
	private String validateContactID(String contactID) {
		// Ensures contact ID is not null and remains within 10 characters maximum
		if(contactID == null || contactID.isBlank() || contactID.length() > maxContactIDLength) {
			throw new IllegalArgumentException("Invalid Contact ID");
		}
		return contactID;
	}
		
	//Name validation method
	private String validateName(String name, String fieldName) {
		// Ensures name is not null
		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException(fieldName + " can not be blank");			
		}
		// To prevent name from exceeding the maximum length
		if (name.length() > maxNameLength) {
			throw new IllegalArgumentException(fieldName + " must be " + maxNameLength + " characters or less");
		}
		return name;
	}
	
	//Phone number validation method
	private String validateNumber(String number) {
		// Ensures number is exactly 10 characters long
		if (number == null || !number.matches("\\d{" + maxNumberLength + "}")) {
			throw new IllegalArgumentException("Number must be exactly " + maxNumberLength + " characters in length");
		}
		return number;
	}
		
	//Address validation method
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
    
	//Accessors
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
	
	//Mutators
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
