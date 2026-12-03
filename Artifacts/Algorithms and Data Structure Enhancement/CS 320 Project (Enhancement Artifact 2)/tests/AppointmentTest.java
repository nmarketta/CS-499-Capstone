/*
 * Name: Nicholas Marketta
 * Date: June 10, 2025 (Updated: 11/15/2026)
 * Purpose: Unit test for testing the appointment class
 */
package tests;

import static org.junit.jupiter.api.Assertions.*;
import java.time.Instant;
import java.util.Date;
import org.junit.jupiter.api.Test;

import appointment.Appointment;

class AppointmentTest {

	//For testing purposes, this method will return a date that is in the future
	private Date getFutureDate() {
		return Date.from(Instant.now().plusSeconds(86400));
	}

	//Test to make sure the appointment is created correctly
	@Test
	void testAppointment() {
		Date date = getFutureDate();

		Appointment appointment = new Appointment("0", date, "Testing");
		assertEquals("0", appointment.getAppointmentID());
		assertEquals(date, appointment.getAppointmentDate());
		assertEquals("Testing", appointment.getDescription());
	}

	//Test to make sure appointment ID can not be null
	@Test
	void testAppointmentIdNull() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Appointment(null, getFutureDate(), "Testing")
		);
	}
	//Test to make sure appointment ID can not be blank
	@Test
	void testAppointmentIdBlank() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Appointment("", getFutureDate(), "Testing")
		);
	}

	//Test to make sure appointment ID can not exceed 10 characters
	@Test
	void testAppointmentIdOverTenCharacters() {

		assertThrows(IllegalArgumentException.class, () -> 
			new Appointment("12345678909", getFutureDate(), "Testing")
		);
	}

	//Test to make sure appointment ID max length of 10 characters is valid
	@Test
	void testAppointmentIdAtTenCharacters() {
		Appointment appointment = new Appointment("1234567890", getFutureDate(), "Testing");
		assertEquals("1234567890", appointment.getAppointmentID()
		);
	}

	//Test to make sure appointment date can not be null
	@Test
	void testAppointmentDateNull() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Appointment("0", null, "Testing")
		);
	}

	//Test to make sure the date can not be in the past
	@Test
	void testAppointmentDateInThePast() {
		Date pastDate = Date.from(Instant.now().minusSeconds(86400));
		
		assertThrows(IllegalArgumentException.class, () -> 
			new Appointment("0", pastDate, "Testing")
		);
	}

	//Test to make sure description can not be null
	@Test
	void testDescriptionNull() {
		
		assertThrows(IllegalArgumentException.class, () -> 
			new Appointment("0", getFutureDate(), null)
		);
	}

	//Test to make sure description can not be blank
	@Test
	void testDescriptionBlank() {

		assertThrows(IllegalArgumentException.class, () -> 
			new Appointment("0", getFutureDate(), " ")
		);
	}

	//Test to make sure description can be exactly 50 characters
	@Test
	void testDescriptionAtFiftyCharacters() {
		
		String description = "M".repeat(50);
		
		Appointment appointment = new Appointment("0", getFutureDate(), description);

		assertEquals(description, appointment.getDescription());
	}

	//Test to make sure description can not exceed 50 characters 
	@Test
	void testDescriptionOverFiftyCharacters() {

		String description = "M".repeat(51);
	
		assertThrows(IllegalArgumentException.class, () -> 
			new Appointment("0", getFutureDate(), description)
		);
	}

	//Test to make sure appointment date is updated correctly
	@Test
	void testSetAppointmentDate() {
		
		Appointment appointment = new Appointment("0", getFutureDate(), "Testing");

		Date newDate = Date.from(Instant.now().plusSeconds(172800));

		appointment.setAppointmentDate(newDate);

		assertEquals(newDate, appointment.getAppointmentDate());
	}

	//Test to make sure invalid appointment date can not be set
	@Test
	void testSetInvalidAppointmentDate() {

		Date date = getFutureDate();

		Appointment appointment = new Appointment("0", date, "Testing");

		assertThrows(IllegalArgumentException.class, () -> 
			appointment.setAppointmentDate(null)
		);

		assertEquals(date, appointment.getAppointmentDate());

		Date pastDate = Date.from(Instant.now().minusSeconds(86400));

		assertThrows(IllegalArgumentException.class, () -> 
			appointment.setAppointmentDate(pastDate)
		);

		assertEquals(date, appointment.getAppointmentDate());
	}
	
	//Test to make sure description is updated correctly
	@Test
	void testSetDescription() {
	
		Appointment appointment = new Appointment("0", getFutureDate(), "Testing");

		appointment.setDescription("New Description");

		assertEquals("New Description", appointment.getDescription());
	}

	//Test to make sure invalid description can not be set
	@Test
	void testSetInvalidDescription() {
		
		Appointment appointment = new Appointment("0", getFutureDate(), "Testing");

		assertThrows(IllegalArgumentException.class, () -> 
			appointment.setDescription(null)
		);

		assertThrows(IllegalArgumentException.class, () -> 
			appointment.setDescription(" ")
		);

		String newDescription = "M".repeat(51);

		assertThrows(IllegalArgumentException.class, () -> 
			appointment.setDescription(newDescription)
		);

		assertEquals("Testing", appointment.getDescription());
	}

	//Test to make sure the appointment date is a defensive copy
	@Test
	void testDefensiveCopy() {
		Date date = getFutureDate();

		Appointment appointment = new Appointment("0", date, "Testing");

		Date retrievedDate = appointment.getAppointmentDate();

		retrievedDate.setTime(0);

		assertNotEquals(retrievedDate, appointment.getAppointmentDate());
	}
}
