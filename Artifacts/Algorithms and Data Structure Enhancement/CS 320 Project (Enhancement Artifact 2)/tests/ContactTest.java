/*
 * Name: Nicholas Marketta
 * Date: 05/25/2025 (Updated: 11/16/2026)
 * Purpose: Unit test for testing the contact class
 */

package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import contact.Contact;

public class ContactTest {
	
	//Test to make sure that Contact holds the necessary data
	@Test
	void testContact() {
		Contact contact = new Contact("0", "John", "Doe", "5555555555", "252 Hickson Ave"); 
		assertEquals("0", contact.getContactID());
		assertEquals("John", contact.getFirstName());
		assertEquals("Doe", contact.getLastName());
		assertEquals("5555555555", contact.getNumber());
		assertEquals("252 Hickson Ave", contact.getAddress());
	}

	//Test to make sure contact ID can not exceed max length
	@Test 
	void testContactIdOverMaxLength() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("JustOverTen", "John", "Doe", "5555555555", "252 Hickson Ave")
		);
	}

	//Test to make sure contact ID can not be null
	@Test 
	void testContactIdNull() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact(null, "John", "Doe", "5555555555", "252 Hickson Ave")
		);
	}

	//Test to make sure contact ID can not be blank
	@Test 
	void testContactIdBlank() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact(" ", "John", "Doe", "5555555555", "252 Hickson Ave")
		);
	}
 
	//Test to make sure that first name can not exceed max length
	@Test 
	void testFirstNameOverMaxLength() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "JustOverTen", "Doe", "5555555555", "252 Hickson Ave")
		);
	}

	//To make sure that first name can not be null
	@Test
	void testFirstNameNull() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", null, "Doe", "5555555555", "252 Hickson Ave")
		);
	}

	//To make sure that first name can not be blank
	@Test
	void testFirstNameBlank() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", " ", "Doe", "5555555555", "252 Hickson Ave")
		);
	}
	
	//Test to make sure that last name can not exceed max length
	@Test
	void testLastNameOverMaxLength() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", "JustOverTen", "5555555555", "252 Hickson Ave")
		);
	}

	//To make sure that last name can not be null
	@Test
	void testLastNameNull() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", null, "5555555555", "252 Hickson Ave")
		);
	}

	//To make sure that last name can not be blank
	@Test
	void testLastNameBlank() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", " ", "5555555555", "252 Hickson Ave")
		);
	}
	
	//Test to make sure that phone number must be ten characters
	@Test
	void testNumberNotExactlyTenCharacters() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", "Doe", "12345678909", "252 Hickson Ave")
		);

		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", "Doe", "123456789", "252 Hickson Ave")
		);
	}

	//Test to make sure that phone number must be numerical
	@Test 
	void testNumberNonNumerical() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", "Doe", "ExactlyTen", "252 Hickson Ave")
		);
	}

	//To make sure that phone number can not be null
	@Test
	void testNumberNull() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", "Doe", null, "252 Hickson Ave")
		);
	}

	//To make sure that phone number can not be blank
	@Test
	void testNumberBlank() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", "Doe", " ", "252 Hickson Ave")
		);
	}

	//Test to make sure that address can not exceed max length
	@Test
	void testAddressOverMaxLength() {

		String longString = "M".repeat(31);

		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", "Doe", "5555555555", longString)
		);
	}
	
	//To make sure that address can not be null
	@Test
	void testAddressNull() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", "Doe", "5555555555", null)
		);
	}

	//To make sure that address can not be blank
	@Test
	void testAddressBlank() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", "Doe", "5555555555", " ")
		);
	}

	//Test to make sure max length works for all elements
	@Test
	void testMaxLengths() {
		String IdMaxString = "2".repeat(10);
		String nameMaxString = "N".repeat(10);
		String numberMaxString = "1".repeat(10);
		String addressMaxString = "A".repeat(30);

		Contact contact = new Contact(IdMaxString, nameMaxString, nameMaxString, numberMaxString, addressMaxString);

		assertEquals("2".repeat(10), contact.getContactID());
		assertEquals("N".repeat(10), contact.getFirstName());
		assertEquals("N".repeat(10), contact.getLastName());
		assertEquals("1".repeat(10), contact.getNumber());
		assertEquals("A".repeat(30), contact.getAddress());
	}

	/*
	 * The next 4 tests will test the mutators to see that they 
	 * only set when requirements are fulfilled and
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

		assertThrows(IllegalArgumentException.class, ()-> 
		contact.setFirstName(" ")
		);
		assertEquals("John", contact.getFirstName());

		assertThrows(IllegalArgumentException.class, ()-> 
		contact.setFirstName(null)
		);
		assertEquals("John", contact.getFirstName());

		assertThrows(IllegalArgumentException.class, ()-> 
			contact.setFirstName("JustOverTen")
		);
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

		assertThrows(IllegalArgumentException.class, ()-> 
		contact.setLastName(" ")
		);
		assertEquals("Doe", contact.getLastName());

		assertThrows(IllegalArgumentException.class, ()-> 
		contact.setLastName(null)
		);
		assertEquals("Doe", contact.getLastName());

		assertThrows(IllegalArgumentException.class, ()-> 
			contact.setLastName("JustOverTen")
		);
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

		assertThrows(IllegalArgumentException.class, ()-> 
			contact.setNumber(" ")
		);
		assertEquals("5555555555", contact.getNumber());

		assertThrows(IllegalArgumentException.class, ()-> 
			contact.setNumber(null)
		);
		assertEquals("5555555555", contact.getNumber());

		assertThrows(IllegalArgumentException.class, ()-> 
			contact.setNumber("12345678909")
		);
		assertEquals("5555555555", contact.getNumber());

		assertThrows(IllegalArgumentException.class, ()-> 
			contact.setNumber("ExactlyTen")
		);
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
		String longString = "M".repeat(31);
		
		Contact contact = new Contact(contactID, firstName, lastName, number, address);

		assertThrows(IllegalArgumentException.class, ()-> 
		contact.setAddress(" ")
		);
		assertEquals("252 Hickson Ave", contact.getAddress());

		assertThrows(IllegalArgumentException.class, ()-> 
		contact.setAddress(null)
		);
		assertEquals("252 Hickson Ave", contact.getAddress());

		assertThrows(IllegalArgumentException.class, ()-> 
			contact.setAddress(longString)
		);
		assertEquals("252 Hickson Ave", contact.getAddress());

		contact.setAddress("123 New Address");
		assertEquals("123 New Address", contact.getAddress());				
	}
}



		


