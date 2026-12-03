/*
 * Name: Nicholas Marketta
 * Date: 05/25/2025 (Updated: 11/14/2026)
 * Purpose: The contact service holds the list of contacts.  
 * They can be added, deleted, and updated here.
 */

package contact;

//UPDATE added Hash and Map imports to change data structure, kept ArrayList and List while adding Comparator for sorting function
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class ContactService {
	//UPDATE Changed Array List to a private HashMap for contacts
	private final Map<String, Contact> contacts = new HashMap<>();

	//UPDATE set ID counter to private to protect from external modification
	private int currID = 0;
	
	//UPDATE Function to add a new contact to the HashMap
	public String addContact(String firstName, String lastName, String number, String address) {
		
		String stringID = Integer.toString(currID);
		Contact contact = new Contact(stringID, firstName, lastName, number, address);
		//UPDATE Add the new contact to the HashMap with the current ID number as the key
		contacts.put(stringID, contact);
		//Increment ID number as each contact is created to keep it unique
		++currID;
		return stringID;
	}

	//UPDATE added a sorting method using an array list from HashMap values that sorts by last name 
	public List<Contact> contactsByLastName() {

		List<Contact> sortedContacts = new ArrayList<>(contacts.values());
		//Sorts by last name, then by first name if last names match
		sortedContacts.sort(Comparator.comparing(Contact::getLastName, String.CASE_INSENSITIVE_ORDER).thenComparing(Contact::getFirstName, String.CASE_INSENSITIVE_ORDER));

		return sortedContacts;
	}

	//Function to validate a contact ID
	private void validateContactID(String contactID) {
		if (contactID == null || contactID.isBlank()) {
			throw new IllegalArgumentException("Contact ID can not be blank");
		}
	}

	//Function to find a contact using its ID
	private Contact findContact(String contactID) {
		
		validateContactID(contactID);
		//UPDATE changed from linear searching to using direct HashMap key-based retrieval
		Contact contact = contacts.get(contactID);

		if (contact == null) {
			throw new IllegalArgumentException("Contact ID does not exist");
		}
		return contact;
	}

	// Function to delete a contact from the list
	public void deleteContact(String contactID) {
		//UPDATE changed to use HashMap key-based retrieval for efficient lookup
		findContact(contactID);

		contacts.remove(contactID);
	}
	
	//Function for updating first name
	public void updateFirstName(String contactID, String firstName) {
		
		Contact contact = findContact(contactID);

		contact.setFirstName(firstName);
	}
	
	//Function for updating last name
	public void updateLastName(String contactID, String lastName) {

		Contact contact = findContact(contactID);
		
		contact.setLastName(lastName);
	}
	
	//Function for updating phone number
	public void updateNumber(String contactID, String number) {

		Contact contact = findContact(contactID);

		contact.setNumber(number);
	}
	
	//Function for updating address
	public void updateAddress(String contactID, String address) {
		
		Contact contact = findContact(contactID);

		contact.setAddress(address);
	}

	//UPDATE added function to get an appointment from the HashMap using contact ID as the key
	public Contact getContact(String contactID) {

		return findContact(contactID);
	}

	//Function to check if a contact ID exists
	public boolean contactExists(String contactID) {

		validateContactID(contactID);
		//UPDATE simplified check using HashMap's containsKey() method
		return contacts.containsKey(contactID);
	}

	//Function to get the number of contacts
	public int getContactCount() {
		//UPDATE changed collection reference to new HashMap
		return contacts.size();
	}
}
