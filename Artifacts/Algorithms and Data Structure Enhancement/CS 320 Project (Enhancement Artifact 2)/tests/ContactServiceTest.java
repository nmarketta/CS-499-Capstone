/*
 * Name: Nicholas Marketta
 * Date: 05/25/2025 
 * Purpose: Unit test for testing the contact service class
 */
package tests;

// UPDATE Removed unused import statements
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

import contact.Contact;
import contact.ContactService;

// UPDATE Removed @AfterEach cleanup method and direct list access, using a separate ContactService instance for each test case instead
public class ContactServiceTest {
	
	// UPDATE Added helper method to create a contact for testing purposes
	private String testContact(ContactService service) {
		return service.addContact("John", "Doe", "5555555555", "252 Hickson Ave");
	}

	// Tests to make sure that a contact can be added and that each field is stored correctly
	@Test
	void testAddContact() {
		// Create an instance of the ContactService class and assert that it exists and is empty
		ContactService service = new ContactService();
		assertEquals(0, service.getContactCount());
		// Add a contact and assert that the ID starts at 0, the count updated, and that the contact exists
		String contactID = testContact(service);
		assertEquals("0", contactID);
		assertEquals(1, service.getContactCount());
		assertTrue(service.contactExists("0"));
		// Get the contact and assert that each field matches the initial values
		Contact contact = service.getContact("0");
		assertEquals("0", contact.getContactID());
		assertEquals("John", contact.getFirstName());
		assertEquals("Doe", contact.getLastName());
		assertEquals("5555555555", contact.getNumber());
		assertEquals("252 Hickson Ave", contact.getAddress());
	}

	// UPDATE Added test to make sure that unique IDs are generated for each contact added
	@Test
	void testUniqueContactIDs() {
		// Create an instance of the ContactService class
		ContactService service = new ContactService();
		// Create three contacts and add them to the list
		String contactID1 = testContact(service);
		String contactID2 = service.addContact("Jane", "Dew", "6666666666", "283 Hockson Ave");
		String contactID3 = service.addContact("Jimmy", "Page", "7777777777", "42 Rock Road");
		// Assert that each contact ID is unique and that the contact count is correct
		assertEquals("0", contactID1);
		assertEquals("1", contactID2);
		assertEquals("2", contactID3);
		assertEquals(3, service.getContactCount());
	}

	// Tests to make sure that a contact can be deleted correctly
	@Test 
	void testDeleteContact() {
		// Create an instance of the ContactService class
		ContactService service = new ContactService();
		// Create three contacts, add them to the list, and check the count
		testContact(service);
		testContact(service);
		testContact(service);
		assertEquals(3, service.getContactCount());
		// Delete the second contact and check that the count is updated
		service.deleteContact("1");
		assertEquals(2, service.getContactCount());
		// Assert that the deleted contact no longer exists and that the other contacts still exist
		assertFalse(service.contactExists("1"));
		assertTrue(service.contactExists("0"));
		assertTrue(service.contactExists("2"));
	}

	// UPDATE Added test to make sure that deleting a contact that does not exist throws an exception
	@Test
	void testDeleteNonExistentContact() {
		
		ContactService service = new ContactService();
		// Create three contacts, add them to the list, and check the count
		testContact(service);
		testContact(service);
		testContact(service);
		assertEquals(3, service.getContactCount());
		// Throws IllegalArgumentException when trying to delete a contact that does not exist
		assertThrows(IllegalArgumentException.class, () -> 
			service.deleteContact("5")
		);
	}

	// UPDATE Added test to make sure that deleting a contact ID that is null throws an exception
	@Test
	void testDeleteNullContactID() {

		ContactService service = new ContactService();
		// Throws IllegalArgumentException when trying to delete a contact with a null ID
		assertThrows(IllegalArgumentException.class, () -> 
			service.deleteContact(null)
		);
	}

	// UPDATE Added test to make sure that deleting a contact ID that is blank throws an exception
	@Test
	void testDeleteBlankContactID() {

		ContactService service = new ContactService();
		// Throws IllegalArgumentException when trying to delete a contact with a blank ID
		assertThrows(IllegalArgumentException.class, () -> 
			service.deleteContact(" ")
		);
	}

	// UPDATE Added test to make sure that a contact can be found correctly
	@Test
	void testGetContact() {
		
		ContactService service = new ContactService();
		// Create a contact and add it to the list, then check that the count is correct
		testContact(service);
		assertEquals(1, service.getContactCount());
		// Get the contact and assert that each field matches the initial values
		Contact contact = service.getContact("0");
		assertEquals("0", contact.getContactID());
		assertEquals("John", contact.getFirstName());
		assertEquals("Doe", contact.getLastName());
		assertEquals("5555555555", contact.getNumber());
		assertEquals("252 Hickson Ave", contact.getAddress());
	}

	//Test to make sure that getting a contact that does not exist throws an exception
	@Test
	void testGetNonExistentContact() {
		
		ContactService service = new ContactService();
		// Create three contacts, add them to the list, and check that the count is correct
		testContact(service);
		testContact(service);
		testContact(service);
		assertEquals(3, service.getContactCount());
		// Throws IllegalArgumentException when trying to get a contact that does not exist
		assertThrows(IllegalArgumentException.class, () -> 
			service.getContact("5")
		);
	}

	// UPDATE Added test to make sure null contact ID throws an exception when trying to get a contact
	@Test
	void testGetNullContactID() {

		ContactService service = new ContactService();
		// Throws IllegalArgumentException when trying to get a contact with a null ID
		assertThrows(IllegalArgumentException.class, () -> 
			service.getContact(null)
		);
	}

	// UPDATE Added test to make sure blank contact ID throws an exception when trying to get a contact
	@Test
	void testGetBlankContactID() {

		ContactService service = new ContactService();
		// Throws IllegalArgumentException when trying to get a contact with a blank ID
		assertThrows(IllegalArgumentException.class, () -> 
			service.getContact(" ")
		);
	}

	// UPDATE Added test to make sure contact exists function works properly
	@Test
	void testContactExists() {
		
		ContactService service = new ContactService();
		// Create a contact and add it to the list
		testContact(service);
		// Check that the contact exists and that a non-existent contact does not exist
		assertTrue(service.contactExists("0"));
		assertFalse(service.contactExists("1"));
	}

	// UPDATE Added test to make sure that null contact ID throws an exception when checking if a contact exists
	@Test
	void testContactExistsNullContactID() {

		ContactService service = new ContactService();
		// Throws IllegalArgumentException when trying to check if a contact exists with a null ID
		assertThrows(IllegalArgumentException.class, () -> 
			service.contactExists(null)
		);
	}

	// UPDATE Added test to make sure that blank contact ID throws an exception when checking if a contact exists
	@Test
	void testContactExistsBlankContactID() {

		ContactService service = new ContactService();
		// Throws IllegalArgumentException when trying to check if a contact exists with a blank ID
		assertThrows(IllegalArgumentException.class, () -> 
			service.contactExists(" ")
		);
	}

	// Test to make sure that a contact's first name can be updated correctly
	@Test
	void testUpdateFirstName() {
		
		ContactService service = new ContactService();
		// Create a contact and add it to the list
		testContact(service);
		// Update the contact's first name and assert that it was updated correctly
		service.updateFirstName("0", "Jane");
		assertEquals("Jane", service.getContact("0").getFirstName());
	}
	
	// Test to make sure that a contact's last name can be updated correctly
	@Test
	void testUpdateLastName() {

		ContactService service = new ContactService();
		// Create a contact and add it to the list
		testContact(service);
		// Update the contact's last name and assert that it was updated correctly
		service.updateLastName("0", "Dover");
		assertEquals("Dover", service.getContact("0").getLastName());
	}
	
	// Test to make sure that a contact's number can be updated correctly
	@Test
	void testUpdateNumber() {

		ContactService service = new ContactService();
		// Create a contact and add it to the list
		testContact(service);
		// Update the contact's number and assert that it was updated correctly
		service.updateNumber("0", "6666666666");
		assertEquals("6666666666", service.getContact("0").getNumber());
	}
	
	// Test to make sure that a contact's address can be updated correctly
	@Test
	void testUpdateAddress() {

		ContactService service = new ContactService();
		// Create a contact and add it to the list
		testContact(service);
		// Update the contact's address and assert that it was updated correctly
		service.updateAddress("0", "72 Hoover Rd");
		assertEquals("72 Hoover Rd", service.getContact("0").getAddress());
	}

	// UPDATE Added test to make sure that invalid first names don't update
	@Test
	void testUpdateInvalidFirstName() {

		ContactService service = new ContactService();
		testContact(service);
		//Throws IllegalArgumentException when trying to update a contact's first name to a blank string
		assertThrows(IllegalArgumentException.class, () -> 
			service.updateFirstName("0", " ")
		);
		//Throws IllegalArgumentException when trying to update a contact's first name to a string that exceeds the maximum length
		assertThrows(IllegalArgumentException.class, () ->
			service.updateFirstName("0", "JustOverTen")
		);
		// Assert that first name was not modified
		assertEquals("John", service.getContact("0").getFirstName());
	}

	// UPDATE Added test to make sure that invalid last names don't update
	@Test
	void testUpdateInvalidLastName() {

		ContactService service = new ContactService();
		testContact(service);
		//Throws IllegalArgumentException when trying to update a contact's last name to a blank string
		assertThrows(IllegalArgumentException.class, () -> 
			service.updateLastName("0", " ")
		);
		//Throws IllegalArgumentException when trying to update a contact's last name to a string that exceeds the maximum length
		assertThrows(IllegalArgumentException.class, () ->
			service.updateLastName("0", "JustOverTen")
		);
		// Assert that last name was not modified
		assertEquals("Doe", service.getContact("0").getLastName());
	}

	// UPATE Addded test to make sure that invalid phone numbers don't update
	@Test 
	void testUpdateInvalidNumber() {

		ContactService service = new ContactService();
		testContact(service);
		// Throws IllegalArgumentException when trying to update a contact's number under 10 characters
		assertThrows(IllegalArgumentException.class, () -> 
			service.updateNumber("0", "123456789")
		);
		// Throws IllegalArgumentException when trying to update a contact's number using a non-numerical character
		assertThrows(IllegalArgumentException.class, () ->
			service.updateNumber("0", "123456789Q")
		);
		// Assert that number was not modified
		assertEquals("5555555555", service.getContact("0").getNumber());
	}

	//UPDATE Added test to make sure invalid addresses don't update
	@Test 
	void testUpdateInvalidAddress () {

		ContactService service = new ContactService();
		testContact(service);
		// Used String.repeat() to create a string just over the character limit
		String invalidAddress = "M".repeat(31);
		//Throws IllegalArgumentException when trying to update a contact's address to a blank string
		assertThrows(IllegalArgumentException.class, () -> 
			service.updateAddress("0", " ")
		);
		//Throws IllegalArgumentException when trying to update a contact's address to a string that exceeds the maximum length
		assertThrows(IllegalArgumentException.class, () ->
			service.updateAddress("0", invalidAddress)
		);
		// Assert that address was not modified
		assertEquals("252 Hickson Ave", service.getContact("0").getAddress());
	}

	//UPDATE Added test to make sure updating a contact that doesn't exist throws an exception
	@Test
	void testUpdateNonExistentContact() {

		ContactService service = new ContactService();
		// Throws IllegalArgumentException when trying to update fields in a non-existant contact
		assertThrows(IllegalArgumentException.class, () ->
			service.updateFirstName("3", "Jimmy")
		);

		assertThrows(IllegalArgumentException.class, () ->
			service.updateLastName("3", "Dewey")
		);

		assertThrows(IllegalArgumentException.class, () ->
			service.updateNumber("3", "1234567890")
		);

		assertThrows(IllegalArgumentException.class, () ->
			service.updateAddress("3", "48 Rock Ave")
		);
	}

	// UPDATE Added test to make sure contact count function updates correctly
	@Test 
	void testGetContactCount() {

		ContactService service = new ContactService();
		// Check that contact count is empty
		assertEquals(0, service.getContactCount());
		// Add a contact to list and check that count is updated to 1
		testContact(service);
		assertEquals(1, service.getContactCount());
		// Add a contact to list and check that count is updated to 2 
		testContact(service);
		assertEquals(2, service.getContactCount());
		// Delete a contact from the list and check that count is updated to 1
		service.deleteContact("0");
		assertEquals(1, service.getContactCount());
	}

	// UPDATE Added test to make sure deleting a contact does not reuse its ID for new contact
	@Test void testContactIdNotReused() {

		ContactService service = new ContactService();
		// Create a contact, add it to the list, and delete it
		service.addContact("John", "Doe", "5555555555", "252 Hickson Ave");
		service.deleteContact("0");
		// Create a new contact
		String newContact = service.addContact("Jane", "Dew", "6666666666", "48 Rock Road");
		// Assert that the new contact's ID is unique from the deleted contact and check to make sure that the old one no longer exists
		assertEquals("1", newContact);
		assertTrue(service.contactExists("1"));
		assertFalse(service.contactExists("0"));
	}

	// UPDATE Test to make sure that contacts are sorted alphabetically by last name and then first name when last names match
	@Test
	void testContactsByLastName() {

		ContactService service = new ContactService();
		// Create four contacts with unique first and last names
		service.addContact("John", "Doe", "5555555555", "252 Hickson Ave");
		service.addContact("Jane", "Doe", "6666666666", "90 Hopper Road");
		service.addContact("Joey", "Apple", "7777777777", "36 Washington Ave");
		service.addContact("Bobby", "Mills", "8888888888", "12 Circle Lane");
		// Retrieve the sorted list of contacts and assert that they are in the correct order
		List<Contact> sortedContacts = service.contactsByLastName();
		assertEquals(4, sortedContacts.size());
		// Assert that the contacts are sorted by last name, or first name when last names match, in ascending order
		assertEquals("Apple", sortedContacts.get(0).getLastName());
		assertEquals("Jane", sortedContacts.get(1).getFirstName());
		assertEquals("John", sortedContacts.get(2).getFirstName());
		assertEquals("Mills", sortedContacts.get(3).getLastName());
	}

	// UPDATE Test to make sure that sorting is case-insensitive for contacts
	@Test void testSortContactsCaseInsensitive() {
		
		ContactService service = new ContactService();
		// Create four contacts with unique first and last names, mixing up lower and upper case letters
		service.addContact("John", "doe", "5555555555", "252 Hickson Ave");
		service.addContact("jane", "Doe", "6666666666", "90 Hopper Road");
		service.addContact("Joey", "APPLE", "7777777777", "36 Washington Ave");
		service.addContact("Bobby", "MiLlS", "8888888888", "12 Circle Lane");
		// Retrieve the sorted list of contacts
		List<Contact> sortedContacts = service.contactsByLastName();
		// Assert that the contacts are sorted by last name, or first name when last names match, in ascending order regardless of upper or lower case characters
		assertEquals("APPLE", sortedContacts.get(0).getLastName());
		assertEquals("jane", sortedContacts.get(1).getFirstName());
		assertEquals("doe", sortedContacts.get(2).getLastName());
		assertEquals("MiLlS", sortedContacts.get(3).getLastName());
	}
}
