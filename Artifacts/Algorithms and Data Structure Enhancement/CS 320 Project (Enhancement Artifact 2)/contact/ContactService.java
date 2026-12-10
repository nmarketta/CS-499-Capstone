/*
 * Name: Nicholas Marketta
 * Date: 05/25/2025 
 * Purpose: The contact service holds the list of contacts.  
 * They can be added, deleted, and updated here.
 */

package contact;

// UPDATE added Hash and Map imports to change data structure, kept ArrayList and List while adding Comparator for sorting function
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class ContactService {
	// UPDATE Changed Array List to a private HashMap for contacts
	private final Map<String, Contact> contacts = new HashMap<>();

	// Set first ID number in list to 0
	// UPDATE Changed to private to prevent external modification of the current ID number
	private int currID = 0;
	
	// UPDATE method to add a new contact to the HashMap
	public String addContact(String firstName, String lastName, String number, String address) {
		// Create a new contact with the current ID number and the given first name, last name, number, and address
		String stringID = Integer.toString(currID);
		Contact contact = new Contact(stringID, firstName, lastName, number, address);
		// UPDATE Add the new contact to the HashMap with the current ID number as the key
		contacts.put(stringID, contact);
		// Increment ID number as each contact is created to keep it unique
		++currID;
		// Return Contact ID to give user confirmation of created contact
		return stringID;
	}

	// UPDATE Added a sorting method using an array list from HashMap values that sorts by last name 
	public List<Contact> contactsByLastName() {
		// Create an ArrayList containing the contacts from the HashMap
		List<Contact> sortedContacts = new ArrayList<>(contacts.values());
		// Sort contacts alphabetically by last name, then by first name if last names match
		// Uses getLastName and getFirstName methods as sorting criteria, with String.CASE_INSENSITIVE_ORDER to ensure that capitalization does not affect sorting order
		sortedContacts.sort(Comparator.comparing(Contact::getLastName, String.CASE_INSENSITIVE_ORDER).thenComparing(Contact::getFirstName, String.CASE_INSENSITIVE_ORDER));
		// Return list
		return sortedContacts;
	}

	// UPDATE Added method to validate a contact ID
	private void validateContactID(String contactID) {
		// Checks whether the ID is null or blank, throwing IllegalArgumentException if so
		if (contactID == null || contactID.isBlank()) {
			throw new IllegalArgumentException("Contact ID can not be blank");
		}
	}

	// UPDATE Added method to find a contact using its ID so that search and validation logic can be reused
	private Contact findContact(String contactID) {
		// Validate contact ID before attempting to find the contact
		validateContactID(contactID);
		// UPDATE changed from linear searching to using direct HashMap key-based retrieval
		Contact contact = contacts.get(contactID);
		// If contactID is not found, throw IllegalArgumentException
		if (contact == null) {
			throw new IllegalArgumentException("Contact ID does not exist");
		}
		// If contactID is found, return contact
		return contact;
	}

	// Function to delete a contact from the list
	public void deleteContact(String contactID) {
		// UPDATE changed to use HashMap key-based retrieval for efficient lookup
		findContact(contactID);
		// Remove the contact from the HashMap
		contacts.remove(contactID);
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

	// UPDATE Added method to get a contact from the HashMap using contact ID as the key
	public Contact getContact(String contactID) {

		return findContact(contactID);
	}

	// UPDATE Added function to check if a contact ID exists
	public boolean contactExists(String contactID) {
		// Validate contact ID before checking if it exists
		validateContactID(contactID);
		// UPDATE simplified check using HashMap's containsKey() method
		return contacts.containsKey(contactID);
	}

	// UPDATE Added function to get the number of contacts stored in the HashMap
	public int getContactCount() {
		// UPDATE changed collection reference to new HashMap
		return contacts.size();
	}
}
