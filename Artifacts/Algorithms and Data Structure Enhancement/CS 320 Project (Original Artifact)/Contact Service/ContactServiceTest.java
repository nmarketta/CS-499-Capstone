/*
 * Name: Nicholas Marketta
 * Date: 05/25/2025
 * Purpose: Unit test for testing the contact service class
 */
package tests;
import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;

import org.junit.jupiter.api.Test;

import contact.ContactService;

public class ContactServiceTest {
	//clears array list after each test to reset contact ID #
	@AfterEach
	void clearArray() throws Exception {
		ContactService.contactList.clear();
	}
	//Checks to see that contacts are being added correctly into the array list
	@Test
	void testAddContact() {
		
		String firstName = "John";
		String lastName = "Doe";
		String number = "5555555555";
		String address = "252 Hickson Ave";
		
		ContactService service = new ContactService();
		assertTrue(ContactService.contactList.isEmpty());
		service.addContact(firstName, lastName, number, address);
		assertFalse(ContactService.contactList.isEmpty());
		assertEquals(0, ContactService.contactList.get(0).getContactID());
		assertEquals(firstName, ContactService.contactList.get(0).getFirstName());
		assertEquals(lastName, ContactService.contactList.get(0).getLastName());
		assertEquals(number, ContactService.contactList.get(0).getNumber());
		assertEquals(address, ContactService.contactList.get(0).getAddress());
	}
	// Adds contacts to list and then tests to see if one can successfully be deleted
	@Test 
	void testDeleteContact() {
		
		String firstName = "John";
		String lastName = "Doe";
		String number = "5555555555";
		String address = "252 Hickson Ave";
		boolean test = false;
		
		ContactService service = new ContactService();
		assertTrue(ContactService.contactList.isEmpty());
		service.addContact(firstName, lastName, number, address);
		service.addContact(firstName, lastName, number, address);
		service.addContact(firstName, lastName, number, address);
		assertEquals(3, ContactService.contactList.size());
		service.deleteContact("1");
		assertEquals(2, ContactService.contactList.size());
		
		for (int i = 0; i < ContactService.contactList.size(); i++) {
			if (ContactService.contactList.get(i).getContactID() == 1) {
				test = true;
			}
		}
		assertFalse(test);
	}
	/*
	 * The next 4 tests check to see that the functions to update first
	 * name, last name, number, and address work properly
	 */
	@Test
	void testUpdateFirstName() {
		
		String firstName = "John";
		String lastName = "Doe";
		String number = "5555555555";
		String address = "252 Hickson Ave";
		
		ContactService service = new ContactService();
		service.addContact(firstName, lastName, number, address);
		assertEquals(firstName, ContactService.contactList.get(0).getFirstName());
		service.updateFirstName("0", "Johnny");
		assertEquals("Johnny", ContactService.contactList.get(0).getFirstName());
	}
	
	@Test
	void testUpdateLastName() {
		
		String firstName = "John";
		String lastName = "Doe";
		String number = "5555555555";
		String address = "252 Hickson Ave";
		
		ContactService service = new ContactService();
		service.addContact(firstName, lastName, number, address);
		assertEquals(lastName, ContactService.contactList.get(0).getLastName());
		service.updateLastName("0", "Dover");
		assertEquals("Dover", ContactService.contactList.get(0).getLastName());
	}
	
	@Test
	void testUpdateNumber() {
		
		String firstName = "John";
		String lastName = "Doe";
		String number = "5555555555";
		String address = "252 Hickson Ave";
		
		ContactService service = new ContactService();
		service.addContact(firstName, lastName, number, address);
		assertEquals(number, ContactService.contactList.get(0).getNumber());
		service.updateNumber("0", "6666666666");
		assertEquals("6666666666", ContactService.contactList.get(0).getNumber());
	}
	
	@Test
	void testUpdateAddress() {
		
		String firstName = "John";
		String lastName = "Doe";
		String number = "5555555555";
		String address = "252 Hickson Ave";
		
		ContactService service = new ContactService();
		service.addContact(firstName, lastName, number, address);
		assertEquals(address, ContactService.contactList.get(0).getAddress());
		service.updateAddress("0", "72 Hoover Rd");
		assertEquals("72 Hoover Rd", ContactService.contactList.get(0).getAddress());
	}
}
