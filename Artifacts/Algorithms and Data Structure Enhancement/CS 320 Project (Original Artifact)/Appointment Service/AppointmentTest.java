/*
 * Name: Nicholas Marketta
 * Date: June 10, 2025
 * Purpose: Unit test for testing the appointment class
 */
package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.Date;
import java.util.Calendar;
import appointment.Appointment;

class AppointmentTest {

	@Test
	void testAppointment() {
		Calendar c = Calendar.getInstance();
		
		c.set(Calendar.MONTH, 01);
		c.set(Calendar.DATE, 05);
		c.set(Calendar.YEAR, 2026);
		Date date = c.getTime();
		
		Appointment appointment = new Appointment("0", date, "Testing");
		assertEquals(0, appointment.getAppointmentID());
		assertEquals(date, appointment.getAppointmentDate());
		assertEquals("Testing", appointment.getDescription());
	}
	//Test to make sure appointment ID can not exceed 10 characters
	@Test
	void testAppointmentIdOverTenCharacters() {
		Date date = new Date();
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("55555555556", date, "Testing");
		});
	}
	//Test to make sure description can not exceed 50 characters 
	@Test
	void testDescriptionOverFiftyCharacters() {
		Date date = new Date();
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("0", date, "Testing for when the description is "
					+ "way way way way way way way way way way way way way way"
					+ "tooooooooooooooooooooo too long");
		});
	}
	/*
	 * The next 2 tests ensure that fields are not left null
	 */
	@Test
	void testAppointmentDateNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("0", null, "Testing");
		});
	}
	@Test
	void testDescriptionNull() {
		Date date = new Date(); 
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("0", date, null);
		});
	}
	// Test to make sure the date can not be in the past
	@Test
	void testAppointmentDateInThePast() {
		Calendar c = Calendar.getInstance();
		
		c.set(Calendar.MONTH, 01);
		c.set(Calendar.DATE, 05);
		c.set(Calendar.YEAR, 2000);
		Date date = c.getTime();
		
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("0", date, "Testing");
		});
	}
	/*
	 * The next three tests check to see that the mutators only
	 * set when requirements are met and throw an error if not
	 */
	
	@Test
	void testSetAppointmentDate() {
		String appointmentID = "0";
		Date date = new Date();
		// Null date variable to test for when date is set to null
		Date nullDate = null;
		// Past date variable to test for when date is set in the past
		Calendar c = Calendar.getInstance();
		c.set(Calendar.MONTH, 01);
		c.set(Calendar.DATE, 05);
		c.set(Calendar.YEAR, 1998);
		Date pastDate = c.getTime();
		
		String description = "Testing";
		
		Appointment appointment = new Appointment(appointmentID, date, description);
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
				appointment.setAppointmentDate(nullDate);
		});
		assertEquals(date, appointment.getAppointmentDate());
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
			appointment.setAppointmentDate(pastDate);
		});
		assertEquals(date, appointment.getAppointmentDate());
	}
	
	@Test
	void testGoodDate() {
		String appointmentID = "0";
		Date date = new Date();
		// Future date variable to make sure date can successfully be set correctly
		Calendar c = Calendar.getInstance();
		c.set(Calendar.MONTH, 01);
		c.set(Calendar.DATE, 05);
		c.set(Calendar.YEAR, 2027);
		Date goodDate = c.getTime();
		
		String description = "Testing";
		
		Appointment appointment = new Appointment(appointmentID, date, description);
		assertEquals(date, appointment.getAppointmentDate());
		appointment.setAppointmentDate(goodDate);
		assertEquals(goodDate, appointment.getAppointmentDate());
	}
	
	@Test
	void testSetDescription() {
		String appointmentID = "0";
		Date date = new Date();
		String description = "Testing";
		
		Appointment appointment = new Appointment(appointmentID, date, description);
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
				appointment.setDescription("");
		});
		assertEquals("Testing", appointment.getDescription());
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
			appointment.setDescription("This description is way too long as the requirement set for descriptions is for it to be fifty characters or under. Therefore, this setting should and will fail.");
		});
		assertEquals("Testing", appointment.getDescription());
		appointment.setDescription("New Description");
		assertEquals("New Description", appointment.getDescription());
	}

}
