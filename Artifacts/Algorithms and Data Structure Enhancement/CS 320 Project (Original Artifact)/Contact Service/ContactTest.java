/*
 * Name: Nicholas Marketta
 * Date: 05/25/2025
 * Purpose: Unit test for testing the contact class
 */

package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import contact.Contact;

public class ContactTest {

	@Test
	void testContact() {
		Contact contact = new Contact("0", "John", "Doe", "5555555555", "252 Hickson Ave"); 
		assertTrue(contact.getContactID() == 0);
		assertTrue(contact.getFirstName().equals("John"));
		assertTrue(contact.getLastName().equals("Doe"));
		assertTrue(contact.getNumber().equals("5555555555"));
		assertTrue(contact.getAddress().equals("252 Hickson Ave"));
			}
	// Test to make sure contact ID can not exceed 10 characters
	@Test 
	void testContactIdOverTenCharacters() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("55555555556", "John", "Doe", "5555555555", "252 Hickson Ave");
		});
	}
	/*
	 * The next 4 tests ensure that the fields are not left null
	 */
	@Test
	void testFirstNameNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("0", null, "Doe", "5555555555", "252 Hickson Ave");
		});
	}
	
	@Test
	void testLastNameNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("0", "John", null, "5555555555", "252 Hickson Ave");
		});
	}
	
	@Test
	void testNumberNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("0", "John", "Doe", null, "252 Hickson Ave");
		});
	}
	
	@Test
	void testAddressNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("0", "John", "Doe", "5555555555", null);
		});
	}
	
	/*
	 * The next four tests ensure the maximum character lengths
	 * are not exceeded for each field
	 */
	@Test 
	void testFirstNameOverTenCharacters() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("0", "JohnnyJohnJo", "Doe", "5555555555", "252 Hickson Ave");
		});
	}
	
	@Test
	void testLastNameOverTenCharacters() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("0", "John", "DoeyDoverDoe", "5555555555", "252 Hickson Ave");
		});
	}
	
	@Test
	void testNumberNotExactlyTenCharacters() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("0", "John", "Doe", "55555555555", "252 Hickson Ave");
		});
	}
	
	@Test
	void testAddressOverThirtyCharacters() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Contact("0", "John", "Doe", "5555555555", "252 HicksonHocksonHavenHoover Avenue");
		});
	}
	/*
	 * The next 4 tests will test the mutators to see that they 
	 * only set a name when requirements are fulfilled and
	 * throw an error if not
	 */
	@Test
	void testSetFirstName() {
		String contactID = "0";
		String firstName = "John";
		String lastName = "Doe";
		String number = "5555555555";
		String address = "252 Hickson Ave";
		
		Contact contact = new Contact(contactID, firstName, lastName, number, address);
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
		contact.setFirstName("");
		});
		assertEquals("John", contact.getFirstName());
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
			contact.setFirstName("LongerThanTenCharacters");
		});
		assertEquals("John", contact.getFirstName());
		contact.setFirstName("Jim");
		assertEquals("Jim", contact.getFirstName());				
	}
	
	@Test
	void testSetLastName() {
		String contactID = "0";
		String firstName = "John";
		String lastName = "Doe";
		String number = "5555555555";
		String address = "252 Hickson Ave";
		
		Contact contact = new Contact(contactID, firstName, lastName, number, address);
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
		contact.setLastName("");
		});
		assertEquals("Doe", contact.getLastName());
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
			contact.setLastName("LongerThanTenCharacters");
		});
		assertEquals("Doe", contact.getLastName());
		contact.setLastName("Domingo");
		assertEquals("Domingo", contact.getLastName());				
	}
	
	@Test
	void testSetNumber() {
		String contactID = "0";
		String firstName = "John";
		String lastName = "Doe";
		String number = "5555555555";
		String address = "252 Hickson Ave";
		
		Contact contact = new Contact(contactID, firstName, lastName, number, address);
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
		contact.setNumber("");
		});
		assertEquals("5555555555", contact.getNumber());
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
			contact.setNumber("1234567891011");
		});
		assertEquals("5555555555", contact.getNumber());
		contact.setNumber("1234567890");
		assertEquals("1234567890", contact.getNumber());				
	}
	
	@Test
	void testSetAddress() {
		String contactID = "0";
		String firstName = "John";
		String lastName = "Doe";
		String number = "5555555555";
		String address = "252 Hickson Ave";
		
		Contact contact = new Contact(contactID, firstName, lastName, number, address);
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
		contact.setAddress("");
		});
		assertEquals("252 Hickson Ave", contact.getAddress());
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
			contact.setAddress("This address is longer than thirty characters and it should not be so it should and will fail to set");
		});
		assertEquals("252 Hickson Ave", contact.getAddress());
		contact.setAddress("123 New Address");
		assertEquals("123 New Address", contact.getAddress());				
	}
}



		


