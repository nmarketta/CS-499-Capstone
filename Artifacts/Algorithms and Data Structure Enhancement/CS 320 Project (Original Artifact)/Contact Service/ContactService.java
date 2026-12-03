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
	// Array List that will contain contacts
	public static List<Contact> contactList = new ArrayList<Contact>();
	// Set first ID number in list to 0
	int currID = 0;
	
	// Function to add a new contact to the list
	public void addContact(String firstName, String lastName, String number, String address) {
		
		String stringID = Integer.toString(currID);
		Contact contact = new Contact(stringID, firstName, lastName, number, address);
		contactList.add(contact.getContactID(), contact);
		// Increment ID number as each contact is created to keep it unique
		++currID;
	}
	
	// Function to delete a contact from the list
	public void deleteContact(String contactID) {
		int integerID = Integer.valueOf(contactID);
		
		for (int i = 0; i < ContactService.contactList.size(); i++) {
			if (ContactService.contactList.get(i).getContactID() == integerID) {
				contactList.remove(i);
			}
		}
	}
	
	//Function for updating first name
	public void updateFirstName(String contactID, String firstName) {
		for (Contact iter : contactList) {
			if (iter.getContactID() == Integer.valueOf(contactID)) {
				iter.setFirstName(firstName);
			}
		}
	}
	
	//Function for updating last name
	public void updateLastName(String contactID, String lastName) {
		for (Contact iter : contactList) {
			if (iter.getContactID() == Integer.valueOf(contactID)) {
				iter.setLastName(lastName);
			}
		}
	}
	
	// Function for updating number
	public void updateNumber(String contactID, String number) {
		for (Contact iter : contactList) {
			if (iter.getContactID() == Integer.valueOf(contactID)) {
				iter.setNumber(number);
			}
		}
	}
	
	//Function for updating address
	public void updateAddress(String contactID, String address) {
		for (Contact iter : contactList) {
			if (iter.getContactID() == Integer.valueOf(contactID)) {
				iter.setAddress(address);
			}
		}
	}
}
