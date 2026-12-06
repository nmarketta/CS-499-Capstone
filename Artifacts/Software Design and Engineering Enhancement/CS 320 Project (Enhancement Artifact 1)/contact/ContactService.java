/*
 * Name: Nicholas Marketta
 * Date: 05/25/2025
 * Purpose: The contact service holds the list of contacts.  
 * They can be added, deleted, and updated here.
 */

package contact;

import java.util.List;
import java.util.ArrayList;

public class ContactService {
	// UPDATE Private Array List that will contain contacts for addition, retrieval, updates, and removal
	private final List<Contact> contactList = new ArrayList<>();
	// Set first ID number in list to 0
	// UPDATE Changed to private to prevent external modification of the current ID number
	private int currID = 0;
	
	// Function to add a new contact to the list
	// UPDATE changed to String to return user confirmation of the contact ID that was created
	public String addContact(String firstName, String lastName, String number, String address) {
		// Create a new contact with the current ID number and the given first name, last name, number, and address
		String stringID = Integer.toString(currID);
		Contact contact = new Contact(stringID, firstName, lastName, number, address);
		// Add the new contact to the list
		contactList.add(contact);
		// Increment ID number as each contact is created to keep it unique
		++currID;
		// UPDATE Return Contact ID to give user confirmation of created contact
		return stringID;
	}

	// UPDATE Added function to validate a contact ID
	private void validateContactID(String contactID) {
		if (contactID == null || contactID.isBlank()) {
			throw new IllegalArgumentException("Contact ID can not be blank");
		}
	}

	// UPDATE Added function to find a contact using its ID so that search and validation logic can be reused
	private Contact findContact(String contactID) {
		// Validate contact ID before attempting to find the contact
		validateContactID(contactID);
		// Check if the contact exists in the list and return it if so
		for (Contact contact : contactList) {
			if (contact.getContactID().equals(contactID)) {
				return contact;
			}
		}
		// Otherwise, throw an exception
		throw new IllegalArgumentException("Contact ID does not exist");
	}

	// Function to delete a contact from the list
	public void deleteContact(String contactID) {
		// UPDATE Use new findContact method to avoid duplicate search logic
		Contact contact = findContact(contactID);
		// Remove the contact from the list
		contactList.remove(contact);
	}
	
	// Function for updating first name
	public void updateFirstName(String contactID, String firstName) {
		// UPDATE Use new findContact method to avoid duplicate search logic
		Contact contact = findContact(contactID);
		// Use setter method to validate and update first name
		contact.setFirstName(firstName);
	}
	
	// Function for updating last name
	public void updateLastName(String contactID, String lastName) {
		// UPDATE Use new findContact method to avoid duplicate search logic
		Contact contact = findContact(contactID);
		// Use setter method to validate and update last name
		contact.setLastName(lastName);
	}
	
	// Function for updating phone number
	public void updateNumber(String contactID, String number) {
		// UPDATE Use new findContact method to avoid duplicate search logic
		Contact contact = findContact(contactID);
		// Use setter method to validate and update phone number
		contact.setNumber(number);
	}
	
	// Function for updating address
	public void updateAddress(String contactID, String address) {
		// UPDATE Use new findContact method to avoid duplicate search logic
		Contact contact = findContact(contactID);
		// Use setter method to validate and update address
		contact.setAddress(address);
	}

	// UPDATE Added function to get a contact from the list
	public Contact getContact(String contactID) {

		return findContact(contactID);
	}

	// UPDATE Added function to check if a contact ID exists in the list
	public boolean contactExists(String contactID) {
		// Validate contact ID before checking if it exists
		validateContactID(contactID);
		// Check if the contact exists in the list and return true if so
		for (Contact contact : contactList) {
			if (contact.getContactID().equals(contactID)) {
				return true;
			}
		}
		// Otherwise, return false
		return false;
	}

	// UPDATE Added function to get the number of contacts in the list
	public int getContactCount() {
		// Return the size of the contact list
		return contactList.size();
	}
}
