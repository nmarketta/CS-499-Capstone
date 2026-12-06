/*
 * Name: Nicholas Marketta
 * Date: 05/25/2025 
 * Purpose: Unit test for testing the contact class
 */

package tests;

// UPDATE Removed unused import statements
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import contact.Contact;

public class ContactTest {
	
	// Test to make sure that Contact holds the necessary data
	@Test
	void testContact() {
		// Create new contact object with valid data
		Contact contact = new Contact("0", "John", "Doe", "5555555555", "252 Hickson Ave"); 
		// Assert that the contact object holds the correct data
		assertEquals("0", contact.getContactID());
		assertEquals("John", contact.getFirstName());
		assertEquals("Doe", contact.getLastName());
		assertEquals("5555555555", contact.getNumber());
		assertEquals("252 Hickson Ave", contact.getAddress());
	}

	// Test to make sure contact ID can not exceed max length
	@Test 
	void testContactIdOverMaxLength() {
		// Throws IllegalArgumentException if contact ID exceeds max length of 10 characters
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("JustOverTen", "John", "Doe", "5555555555", "252 Hickson Ave")
		);
	}

	// UPDATE Added test to make sure contact ID can not be null
	@Test 
	void testContactIdNull() {
		// Throws IllegalArgumentException if contact ID is null
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact(null, "John", "Doe", "5555555555", "252 Hickson Ave")
		);
	}

	// UPDATE Added test to make sure contact ID can not be blank
	@Test 
	void testContactIdBlank() {
		// Throws IllegalArgumentException if contact ID is blank
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact(" ", "John", "Doe", "5555555555", "252 Hickson Ave")
		);
	}
 
	// Test to make sure that first name can not exceed max length
	@Test 
	void testFirstNameOverMaxLength() {
		// Throws IllegalArgumentException if first name exceeds max length of 10 characters
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "JustOverTen", "Doe", "5555555555", "252 Hickson Ave")
		);
	}

	// Test to make sure that first name can not be null
	@Test
	void testFirstNameNull() {
		// Throws IllegalArgumentException if first name is null
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", null, "Doe", "5555555555", "252 Hickson Ave")
		);
	}
 
	// Test to make sure that first name can not be blank
	@Test
	void testFirstNameBlank() {
		// Throws IllegalArgumentException if first name is blank
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", " ", "Doe", "5555555555", "252 Hickson Ave")
		);
	}
	
	// Test to make sure that last name can not exceed max length
	@Test
	void testLastNameOverMaxLength() {
		// Throws IllegalArgumentException if last name exceeds max length of 10 characters
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", "JustOverTen", "5555555555", "252 Hickson Ave")
		);
	}

	// Test to make sure that last name can not be null
	@Test
	void testLastNameNull() {
		// Throws IllegalArgumentException if last name is null
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", null, "5555555555", "252 Hickson Ave")
		);
	}

	// Test to make sure that last name can not be blank
	@Test
	void testLastNameBlank() {
		// Throws IllegalArgumentException if last name is blank
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", " ", "5555555555", "252 Hickson Ave")
		);
	}
	
	// Test to make sure that phone number must be ten characters
	@Test
	void testNumberNotExactlyTenCharacters() {
		// Throws IllegalArgumentException if phone number is over ten characters
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", "Doe", "12345678909", "252 Hickson Ave")
		);
		// Throws IllegalArgumentException if phone number is under ten characters
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", "Doe", "123456789", "252 Hickson Ave")
		);
	}

	// UPDATE Added test to make sure that phone number must be numerical
	@Test 
	void testNumberNonNumerical() {
		// Throws IllegalArgumentException if phone number is not numerical
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", "Doe", "ExactlyTen", "252 Hickson Ave")
		);
	}

	// Test to make sure that phone number can not be null
	@Test
	void testNumberNull() {
		// Throws IllegalArgumentException if phone number is null
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", "Doe", null, "252 Hickson Ave")
		);
	}

	// Test to make sure that phone number can not be blank
	@Test
	void testNumberBlank() {
		// Throws IllegalArgumentException if phone number is blank
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", "Doe", " ", "252 Hickson Ave")
		);
	}

	// Test to make sure that address can not exceed max length
	@Test
	void testAddressOverMaxLength() {
		// Used String.repeat() method to create a string that exceeds the max length of 30 characters
		String longString = "M".repeat(31);
		// Throws IllegalArgumentException if address exceeds max length of 30 characters
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", "Doe", "5555555555", longString)
		);
	}
	
	// Test to make sure that address can not be null
	@Test
	void testAddressNull() {
		// Throws IllegalArgumentException if address is null
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", "Doe", "5555555555", null)
		);
	}

	// Test to make sure that address can not be blank
	@Test
	void testAddressBlank() {
		// Throws IllegalArgumentException if address is blank
		assertThrows(IllegalArgumentException.class, () -> 
			new Contact("0", "John", "Doe", "5555555555", " ")
		);
	}

	// UPDATE Added test to make sure max length works for all elements
	@Test
	void testMaxLengths() {
		// Create strings for each element that are at the max length
		String IdMaxString = "2".repeat(10);
		String nameMaxString = "N".repeat(10);
		String numberMaxString = "1".repeat(10);
		String addressMaxString = "A".repeat(30);
		// Create new contact object with max length strings
		Contact contact = new Contact(IdMaxString, nameMaxString, nameMaxString, numberMaxString, addressMaxString);
		// Assert that the contact object holds the correct data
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
		// Create new contact object with valid data
		Contact contact = new Contact(contactID, firstName, lastName, number, address);
		// Assert that exception is thrown when trying to set first name to a blank string
		assertThrows(IllegalArgumentException.class, ()-> 
		contact.setFirstName(" ")
		);
		assertEquals("John", contact.getFirstName());
		// Assert that exception is thrown when trying to set first name to null
		assertThrows(IllegalArgumentException.class, ()-> 
		contact.setFirstName(null)
		);
		assertEquals("John", contact.getFirstName());
		// Assert that exception is thrown when trying to set first name to string over max length
		assertThrows(IllegalArgumentException.class, ()-> 
			contact.setFirstName("JustOverTen")
		);
		assertEquals("John", contact.getFirstName());
		// Assert that first name is set correctly when valid data is provided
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

		// Assert that exception is thrown when trying to set last name to a blank string
		assertThrows(IllegalArgumentException.class, ()-> 
		contact.setLastName(" ")
		);
		assertEquals("Doe", contact.getLastName());
		// Assert that exception is thrown when trying to set last name to null
		assertThrows(IllegalArgumentException.class, ()-> 
		contact.setLastName(null)
		);
		assertEquals("Doe", contact.getLastName());
		// Assert that exception is thrown when trying to set last name to string over max length
		assertThrows(IllegalArgumentException.class, ()-> 
			contact.setLastName("JustOverTen")
		);
		assertEquals("Doe", contact.getLastName());
		// Assert that last name is set correctly when valid data is provided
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

		// Assert that exception is thrown when trying to set number to a blank string
		assertThrows(IllegalArgumentException.class, ()-> 
			contact.setNumber(" ")
		);
		assertEquals("5555555555", contact.getNumber());

		// Assert that exception is thrown when trying to set number to null
		assertThrows(IllegalArgumentException.class, ()-> 
			contact.setNumber(null)
		);
		assertEquals("5555555555", contact.getNumber());
		// Assert that exception is thrown when trying to set number to string over max length
		assertThrows(IllegalArgumentException.class, ()-> 
			contact.setNumber("12345678909")
		);
		assertEquals("5555555555", contact.getNumber());
		// Assert that exception is thrown when trying to set number to a non-numerical string
		assertThrows(IllegalArgumentException.class, ()-> 
			contact.setNumber("ExactlyTen")
		);
		assertEquals("5555555555", contact.getNumber());
		// Assert that number is set correctly when valid data is provided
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
		// Assert that exception is thrown when trying to set address to a blank string
		assertThrows(IllegalArgumentException.class, ()-> 
		contact.setAddress(" ")
		);
		assertEquals("252 Hickson Ave", contact.getAddress());
		// Assert that exception is thrown when trying to set address to null
		assertThrows(IllegalArgumentException.class, ()-> 
		contact.setAddress(null)
		);
		assertEquals("252 Hickson Ave", contact.getAddress());
		// Assert that exception is thrown when trying to set address to string over max length
		assertThrows(IllegalArgumentException.class, ()-> 
			contact.setAddress(longString)
		);
		assertEquals("252 Hickson Ave", contact.getAddress());
		// Assert that address is set correctly when valid data is provided
		contact.setAddress("123 New Address");
		assertEquals("123 New Address", contact.getAddress());				
	}
}



		


