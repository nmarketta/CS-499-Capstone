/*
 * Name: Nicholas Marketta
 * Date: June 10, 2025 
 * Purpose: Unit test for testing the appointment class
 */
package tests;
// UPDATE removed unused import statements
import static org.junit.jupiter.api.Assertions.*;
import java.time.Instant;
import java.util.Date;
import org.junit.jupiter.api.Test;

import appointment.Appointment;

class AppointmentTest {

	// UPDATE Added reusable helper method to generate valid future dates and avoid duplicating date creation logic throughout tests
	private Date getFutureDate() {
		return Date.from(Instant.now().plusSeconds(86400));
	}

	// Test to make sure the appointment is created correctly
	@Test
	void testAppointment() {
		// UPDATE Used getFutureDate() method instead of using new date logic in each test
		Date date = getFutureDate();
		// Create an instance of the Appointment class and assert that the appointment ID, date, and description are stored correctly
		Appointment appointment = new Appointment("0", date, "Testing");
		// UPDATE Changed the expected appointment ID to a String from an integer to match the updated return type of getAppointmentID()
		assertEquals("0", appointment.getAppointmentID());
		assertEquals(date, appointment.getAppointmentDate());
		assertEquals("Testing", appointment.getDescription());
	}

	// UPDATE Added test to make sure appointment ID can not be null
	@Test
	void testAppointmentIdNull() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Appointment(null, getFutureDate(), "Testing")
		);
	}
	// UPDATE Added test to make sure appointment ID can not be blank
	@Test
	void testAppointmentIdBlank() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Appointment(" ", getFutureDate(), "Testing")
		);
	}

	// Test to make sure appointment ID can not exceed 10 characters
	@Test
	void testAppointmentIdOverTenCharacters() {

		assertThrows(IllegalArgumentException.class, () -> 
			new Appointment("12345678909", getFutureDate(), "Testing")
		);
	}

	// UPDATE Added test to make sure appointment ID max length of 10 characters is valid
	@Test
	void testAppointmentIdAtTenCharacters() {
		Appointment appointment = new Appointment("1234567890", getFutureDate(), "Testing");
		assertEquals("1234567890", appointment.getAppointmentID()
		);
	}

	// Test to make sure appointment date can not be null
	@Test
	void testAppointmentDateNull() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Appointment("0", null, "Testing")
		);
	}

	// Test to make sure the date can not be in the past
	@Test
	void testAppointmentDateInThePast() {
		// UPDATE Utilized Instant to create a date in the past for testing instead of hardcoding a specific calendar date
		Date pastDate = Date.from(Instant.now().minusSeconds(86400));
		// Throws IllegalArgumentException when appointment date is in the past
		assertThrows(IllegalArgumentException.class, () -> 
			new Appointment("0", pastDate, "Testing")
		);
	}

	// Test to make sure description can not be null
	@Test
	void testDescriptionNull() {
		
		assertThrows(IllegalArgumentException.class, () -> 
			new Appointment("0", getFutureDate(), null)
		);
	}

	// UPDATE Added test to make sure description can not be blank
	@Test
	void testDescriptionBlank() {

		assertThrows(IllegalArgumentException.class, () -> 
			new Appointment("0", getFutureDate(), " ")
		);
	}

	// UPDATE Added test to make sure description can be exactly 50 characters
	@Test
	void testDescriptionAtFiftyCharacters() {
		// UPDATE Used String.repeat() to generate a description of exactly 50 characters for testing instead of hardcoding a specific string
		String description = "M".repeat(50);
		// Create an instance of Appointment with description of exactly 50 characters
		Appointment appointment = new Appointment("0", getFutureDate(), description);
		// Assert that the description is stored correctly
		assertEquals(description, appointment.getDescription());
	}

	// Test to make sure description can not exceed 50 characters 
	@Test
	void testDescriptionOverFiftyCharacters() {
		// UPDATE Used String.repeat() to generate a description of 51 characters for testing instead of hardcoding a specific string
		String description = "M".repeat(51);
		// Throws IllegalArgumentException when description exceeds 50 characters
		assertThrows(IllegalArgumentException.class, () -> 
			new Appointment("0", getFutureDate(), description)
		);
	}

	// Test to make sure appointment date is updated correctly
	@Test
	void testSetAppointmentDate() {
		// Create an instance of appointment with a valid future date and description
		Appointment appointment = new Appointment("0", getFutureDate(), "Testing");
		// UPDATE Create a valid future date using Instant instead of hardcoding a specific calendar date
		Date newDate = Date.from(Instant.now().plusSeconds(172800));
		// Set the new date to the valid future date
		appointment.setAppointmentDate(newDate);
		// Assert that the appointment date is updated correctly
		assertEquals(newDate, appointment.getAppointmentDate());
	}

	// UPDATE Added separate test to make sure invalid appointment date can not be set
	@Test
	void testSetInvalidAppointmentDate() {
		// Get future date for initial appointment creation
		Date date = getFutureDate();
		// Create an instance of appointment with a valid future date and description
		Appointment appointment = new Appointment("0", date, "Testing");
		// Throws IllegalArgumentException when appointment date is null
		assertThrows(IllegalArgumentException.class, () -> 
			appointment.setAppointmentDate(null)
		);
		// Assert date was not changed to null
		assertEquals(date, appointment.getAppointmentDate());
		// Create a past date for testing
		Date pastDate = Date.from(Instant.now().minusSeconds(86400));
		// Throws IllegalArgumentException when appointment date is in the past
		assertThrows(IllegalArgumentException.class, () -> 
			appointment.setAppointmentDate(pastDate)
		);
		// Assert date was not changed to past date
		assertEquals(date, appointment.getAppointmentDate());
	}
	
	// Test to make sure description is updated correctly
	@Test
	void testSetDescription() {
		// Create an instance of appointment with a valid future date and description
		Appointment appointment = new Appointment("0", getFutureDate(), "Testing");
		// Update description using a valid String
		appointment.setDescription("New Description");
		// Assert description was updated
		assertEquals("New Description", appointment.getDescription());
	}

	// UPDATE Added separate test to make sure invalid description can not be set
	@Test
	void testSetInvalidDescription() {
		// Create an instance of appointment with a valid future date and description
		Appointment appointment = new Appointment("0", getFutureDate(), "Testing");
		// Throws IllegalArgumentException when description is null
		assertThrows(IllegalArgumentException.class, () -> 
			appointment.setDescription(null)
		);
		// Throws IllegalArgumentException when description is blank
		assertThrows(IllegalArgumentException.class, () -> 
			appointment.setDescription(" ")
		);
		// Create a string of exactly 51 characters using String.repeat()
		String newDescription = "M".repeat(51);
		// Throws IllegalArgumentException when trying to set newDescription
		assertThrows(IllegalArgumentException.class, () -> 
			appointment.setDescription(newDescription)
		);
		// Assert description was not updated
		assertEquals("Testing", appointment.getDescription());
	}

	//UPDATE Added test to make sure the appointment date is a defensive copy
	@Test
	void testDefensiveCopy() {
		// Get future date for initial appointment creation
		Date date = getFutureDate();
		// Create an instance of appointment with a valid future date and description
		Appointment appointment = new Appointment("0", date, "Testing");
		// Store retrieved appointment date in a variable
		Date retrievedDate = appointment.getAppointmentDate();
		// Attempt to modify the retrieved Date object
		retrievedDate.setTime(0);
		// Assert that the appointment date was not updated
		assertNotEquals(retrievedDate, appointment.getAppointmentDate());
	}
}
