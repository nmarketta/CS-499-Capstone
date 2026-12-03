/*
 * Name: Nicholas Marketta
 * Date: 05/25/2025 (Upated: 11/16/2026)
 * Purpose: Unit test for testing the contact service class
 */
package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;

import contact.Contact;
import contact.ContactService;

public class ContactServiceTest {
	//For testing purposes, this method will create a contact
	private String testContact(ContactService service) {
		return service.addContact("John", "Doe", "5555555555", "252 Hickson Ave");
	}

	//Tests to make sure that a contact can be added correctly
	@Test
	void testAddContact() {
		
		ContactService service = new ContactService();
		assertEquals(0, service.getContactCount());

		String contactID = testContact(service);
		assertEquals("0", contactID);
		assertEquals(1, service.getContactCount());
		assertTrue(service.contactExists("0"));

		Contact contact = service.getContact("0");
		assertEquals("0", contact.getContactID());
		assertEquals("John", contact.getFirstName());
		assertEquals("Doe", contact.getLastName());
		assertEquals("5555555555", contact.getNumber());
		assertEquals("252 Hickson Ave", contact.getAddress());
	}

	//Test to make sure that unique IDs are generated for each contact added
	@Test
	void testUniqueContactIDs() {

		ContactService service = new ContactService();

		String contactID1 = testContact(service);
		String contactID2 = service.addContact("Jane", "Dew", "6666666666", "283 Hockson Ave");
		String contactID3 = service.addContact("Jimmy", "Page", "7777777777", "42 Rock Road");

		assertEquals("0", contactID1);
		assertEquals("1", contactID2);
		assertEquals("2", contactID3);
		assertEquals(3, service.getContactCount());
	}

	//Tests to make sure that a contact can be deleted correctly
	@Test 
	void testDeleteContact() {
		
		ContactService service = new ContactService();

		testContact(service);
		testContact(service);
		testContact(service);
		assertEquals(3, service.getContactCount());

		service.deleteContact("1");
		assertEquals(2, service.getContactCount());

		assertFalse(service.contactExists("1"));
		assertTrue(service.contactExists("0"));
		assertTrue(service.contactExists("2"));
	}

	//Test to make sure that deleting a contact that does not exist throws an exception
	@Test
	void testDeleteNonExistentContact() {
		
		ContactService service = new ContactService();

		testContact(service);
		testContact(service);
		testContact(service);
		assertEquals(3, service.getContactCount());

		assertThrows(IllegalArgumentException.class, () -> 
			service.deleteContact("5")
		);
	}

	//Test to make sure that deleting a contact ID that is null throws an exception
	@Test
	void testDeleteNullContactID() {

		ContactService service = new ContactService();

		assertThrows(IllegalArgumentException.class, () -> 
			service.deleteContact(null)
		);
	}

	//Test to make sure that deleting a contact ID that is blank throws an exception
	@Test
	void testDeleteBlankContactID() {

		ContactService service = new ContactService();

		assertThrows(IllegalArgumentException.class, () -> 
			service.deleteContact(" ")
		);
	}

	//Test to make sure that a contact can be found correctly
	@Test
	void testGetContact() {

		ContactService service = new ContactService();

		testContact(service);
		assertEquals(1, service.getContactCount());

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

		testContact(service);
		testContact(service);
		testContact(service);
		assertEquals(3, service.getContactCount());

		assertThrows(IllegalArgumentException.class, () -> 
			service.getContact("5")
		);
	}

	//Test to make sure null contact ID throws an exception when trying to get a contact
	@Test
	void testGetNullContactID() {

		ContactService service = new ContactService();

		assertThrows(IllegalArgumentException.class, () -> 
			service.getContact(null)
		);
	}

	//Test to make sure blank contact ID throws an exception when trying to get a contact
	@Test
	void testGetBlankContactID() {

		ContactService service = new ContactService();

		assertThrows(IllegalArgumentException.class, () -> 
			service.getContact(" ")
		);
	}

	//Test to make sure contact exists function works properly
	@Test
	void testContactExists() {
		
		ContactService service = new ContactService();

		testContact(service);
		assertTrue(service.contactExists("0"));
		assertFalse(service.contactExists("1"));
	}

	//Test to make sure that null contact ID throws an exception when checking if a contact exists
	@Test
	void testContactExistsNullContactID() {

		ContactService service = new ContactService();

		assertThrows(IllegalArgumentException.class, () -> 
			service.contactExists(null)
		);
	}

	//Test to make sure that blank contact ID throws an exception when checking if a contact exists
	@Test
	void testContactExistsBlankContactID() {

		ContactService service = new ContactService();

		assertThrows(IllegalArgumentException.class, () -> 
			service.contactExists(" ")
		);
	}

	//Test to make sure that a contact's first name can be updated correctly
	@Test
	void testUpdateFirstName() {
		
		ContactService service = new ContactService();

		testContact(service);

		service.updateFirstName("0", "Jane");
		assertEquals("Jane", service.getContact("0").getFirstName());
	}
	
	//Test to make sure that a contact's last name can be updated correctly
	@Test
	void testUpdateLastName() {

		ContactService service = new ContactService();
		testContact(service);

		service.updateLastName("0", "Dover");
		assertEquals("Dover", service.getContact("0").getLastName());
	}
	
	//Test to make sure that a contact's number can be updated correctly
	@Test
	void testUpdateNumber() {

		ContactService service = new ContactService();
		testContact(service);

		service.updateNumber("0", "6666666666");
		assertEquals("6666666666", service.getContact("0").getNumber());
	}
	
	//Test to make sure that a contact's address can be updated correctly
	@Test
	void testUpdateAddress() {

		ContactService service = new ContactService();
		testContact(service);

		service.updateAddress("0", "72 Hoover Rd");
		assertEquals("72 Hoover Rd", service.getContact("0").getAddress());
	}

	//Test to make sure that invalid first names don't update
	@Test
	void testUpdateInvalidFirstName() {

		ContactService service = new ContactService();
		testContact(service);

		assertThrows(IllegalArgumentException.class, () -> 
			service.updateFirstName("0", " ")
		);

		assertThrows(IllegalArgumentException.class, () ->
			service.updateFirstName("0", "JustOverTen")
		);

		assertEquals("John", service.getContact("0").getFirstName());
	}

	//Test to make sure that invalid last names don't update
	@Test
	void testUpdateInvalidLastName() {

		ContactService service = new ContactService();
		testContact(service);

		assertThrows(IllegalArgumentException.class, () -> 
			service.updateLastName("0", " ")
		);

		assertThrows(IllegalArgumentException.class, () ->
			service.updateLastName("0", "JustOverTen")
		);

		assertEquals("Doe", service.getContact("0").getLastName());
	}

	//Test to make sure that invalid phone numbers don't update
	@Test 
	void testUpdateInvalidNumber() {

		ContactService service = new ContactService();
		testContact(service);

		assertThrows(IllegalArgumentException.class, () -> 
			service.updateNumber("0", "123456789")
		);

		assertThrows(IllegalArgumentException.class, () ->
			service.updateNumber("0", "123456789Q")
		);

		assertEquals("5555555555", service.getContact("0").getNumber());
	}

	//Test to make sure invalid addresses don't update
	@Test 
	void testUpdateInvalidAddress () {

		ContactService service = new ContactService();
		testContact(service);
		String invalidAddress = "M".repeat(31);

		assertThrows(IllegalArgumentException.class, () -> 
			service.updateAddress("0", " ")
		);

		assertThrows(IllegalArgumentException.class, () ->
			service.updateAddress("0", invalidAddress)
		);

		assertEquals("252 Hickson Ave", service.getContact("0").getAddress());
	}

	//Test to make sure updating a contact that doesn't exist throws an exception
	@Test
	void testUpdateNonExistentContact() {

		ContactService service = new ContactService();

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

	//Test to make sure contact count function updates correctly
	@Test 
	void testGetContactCount() {

		ContactService service = new ContactService();

		assertEquals(0, service.getContactCount());

		testContact(service);
		assertEquals(1, service.getContactCount());

		testContact(service);
		assertEquals(2, service.getContactCount());

		service.deleteContact("0");
		assertEquals(1, service.getContactCount());
	}

	//Test to make sure deleting a contact does not reuse its ID for new contact
	@Test
	void testContactIdNotReused() {

		ContactService service = new ContactService();

		service.addContact("John", "Doe", "5555555555", "252 Hickson Ave");
		service.deleteContact("0");

		String newContact = service.addContact("Jane", "Dew", "6666666666", "48 Rock Road");

		assertEquals("1", newContact);
		assertTrue(service.contactExists("1"));
		assertFalse(service.contactExists("0"));
	}

	//UPDATE Test to make sure that contacts are sorted alphabetically by last name and then first name when last names match
	@Test
	void testContactsByLastName() {

		ContactService service = new ContactService();

		service.addContact("John", "Doe", "5555555555", "252 Hickson Ave");
		service.addContact("Jane", "Doe", "6666666666", "90 Hopper Road");
		service.addContact("Joey", "Apple", "7777777777", "36 Washington Ave");
		service.addContact("Bobby", "Mills", "8888888888", "12 Circle Lane");

		List<Contact> sortedContacts = service.contactsByLastName();

		assertEquals(4, sortedContacts.size());

		assertEquals("Apple", sortedContacts.get(0).getLastName());
		assertEquals("Jane", sortedContacts.get(1).getFirstName());
		assertEquals("John", sortedContacts.get(2).getFirstName());
		assertEquals("Mills", sortedContacts.get(3).getLastName());
	}

	//UPDATE Test to make sure that sorting is case-insensitive for contacts
	@Test void testSortContactsCaseInsensitive() {
		
		ContactService service = new ContactService();

		service.addContact("John", "doe", "5555555555", "252 Hickson Ave");
		service.addContact("jane", "Doe", "6666666666", "90 Hopper Road");
		service.addContact("Joey", "APPLE", "7777777777", "36 Washington Ave");
		service.addContact("Bobby", "MiLlS", "8888888888", "12 Circle Lane");

		List<Contact> sortedContacts = service.contactsByLastName();

		assertEquals("APPLE", sortedContacts.get(0).getLastName());
		assertEquals("jane", sortedContacts.get(1).getFirstName());
		assertEquals("doe", sortedContacts.get(2).getLastName());
		assertEquals("MiLlS", sortedContacts.get(3).getLastName());
	}
}
