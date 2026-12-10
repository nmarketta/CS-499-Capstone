/*
 * Name: Nicholas Marketta
 * Date: June 10, 2025 
 * Purpose: Unit test for testing the appointment service class
 */
package tests;

// UPDATE Removed unused import statements
import static org.junit.jupiter.api.Assertions.*;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import org.junit.jupiter.api.Test;

import appointment.Appointment;
import appointment.AppointmentService;

// UPDATE Removed @AfterEach cleanup method and direct HashMap access, using a separate AppointmentService instance for each test case instead 
class AppointmentServiceTest {
	
	// UPDATE Added reusable helper method to generate valid future dates and avoid duplicating date creation logic throughout tests
	private Date getFutureDate() {
		return Date.from(Instant.now().plusSeconds(86400));
	}

	// Test to make sure that appointments can be successfully added and that ID, date, and description is stored correctly
	@Test
	void testAddAppointment() {
		// Create an instance of the AppointmentService class
		AppointmentService service = new AppointmentService();
		// UPDATE Used getFutureDate() method instead of using new date logic in each test
		Date date = getFutureDate();
		String description = "Testing adding appointments";
		String appointmentID = service.addAppointment(date, description);
		// Assert that appointment ID was generated, appointment count is correct, and that the appointment exists in the list
		assertEquals("0", appointmentID);
		assertEquals(1, service.getAppointmentCount());
		assertTrue(service.appointmentExists("0"));
		// Get the appointment and assert that the date and description match the initial values
		Appointment appointment = service.getAppointment("0");
		assertEquals(date, appointment.getAppointmentDate());
		assertEquals(description, appointment.getDescription());
	}

	// UPDATE Added test to make sure appointment ID can not be null when deleting
	@Test 
	void testDeleteAppointmentIdNull() {
		AppointmentService service = new AppointmentService();
		// Throws IllegalArgumentException when appointment ID is null
		assertThrows(IllegalArgumentException.class, () -> 
			service.deleteAppointment(null)
		);
	}

	// UPDATE Added test to make sure appointment ID can not be blank when deleting
	@Test
	void testDeleteAppointmentIdBlank() {
		AppointmentService service = new AppointmentService();
		// Throws IllegalArgumentException when appointment ID is blank
		assertThrows(IllegalArgumentException.class, () -> 
			service.deleteAppointment(" ")
		);
	}

	// UPDATE Added test to make sure an appointment can be found using its ID
	@Test 
	void testGetAppointment() {
		AppointmentService service = new AppointmentService();
		// Create future date and description
		Date date = getFutureDate();
		String description = "Testing getting appointments";
		// Add an appointment to the service
		service.addAppointment(date, description);
		// Variable for retrieved appointment
		Appointment appointment = service.getAppointment("0");
		// Assert that each field matches the initial values
		assertEquals("0", appointment.getAppointmentID());
		assertEquals(date, appointment.getAppointmentDate());
		assertEquals(description, appointment.getDescription());
	}

	// UPDATE Added test to make sure looking up an appointment that does not exist throws an exception
	@Test
	void testGetAppointmentNotFound() {
		AppointmentService service = new AppointmentService();
		// Throws IllegalArgumentException when appointment ID does not exist
		assertThrows(IllegalArgumentException.class, () -> 
			service.getAppointment("3")
		);
	}

	// UPDATE Added test to make sure appointment ID can not be null when looking up an appointment
	@Test
	void testGetAppointmentIdNull() {
		AppointmentService service = new AppointmentService();
		// Throws IllegalArgumentException when appointment ID is null
		assertThrows(IllegalArgumentException.class, () -> 
			service.getAppointment(null)
		);
	}

	// UPDATE Added test to make sure appointment ID can not be blank when looking up an appointment
	@Test
	void testGetAppointmentIdBlank() {
		AppointmentService service = new AppointmentService();
		// Throws IllegalArgumentException when appointment ID is blank
		assertThrows(IllegalArgumentException.class, () -> 
			service.getAppointment(" ")
		);
	}

	// UPDATE Added test to make sure appointmentExists() correctly detects existing and nonexistent appointment IDs
	@Test
	void testAppointmentExists() {
		AppointmentService service = new AppointmentService();
		// Add an appointment to the service
		service.addAppointment(getFutureDate(), "Testing appointment exists function");
		// Assert that the correct appointment ID exists
		assertTrue(service.appointmentExists("0"));
		assertFalse(service.appointmentExists("1"));
	}

	// UPDATE Added test to make sure appointmentExists() throws exception when ID is null
	@Test
	void testAppointmentExistsIdNull() {
		AppointmentService service = new AppointmentService();
		// Throws IllegalArgumentException when appointment ID is null
		assertThrows(IllegalArgumentException.class, () -> 
			service.appointmentExists(null)
		);
	}

	// UPDATE Added test to make sure appointmentExists() throws exception when ID is blank
	@Test
	void testAppointmentExistsIdBlank() {
		AppointmentService service = new AppointmentService();
		// Throws IllegalArgumentException when appointment ID is blank
		assertThrows(IllegalArgumentException.class, () -> 
			service.appointmentExists(" ")
		);
	}

	// UPDATE Added test to make sure appointment count function works properly
	@Test
	void testAppointmentCount() {
		AppointmentService service = new AppointmentService();
		// Assert that the list is empty
		assertEquals(0, service.getAppointmentCount());
		// Add an appointment and assert that the count increments correctly
		service.addAppointment(getFutureDate(), "New appointment");
		assertEquals(1, service.getAppointmentCount());
		// Add another appointment and assert that the count increments correctly
		service.addAppointment(getFutureDate(), "Another appointment");
		assertEquals(2, service.getAppointmentCount());
		// Delete an appointment and assert that the count decrements correctly
		service.deleteAppointment("0");
		assertEquals(1, service.getAppointmentCount());
	}

	// UPDATE Added test to ensure deleting an appointment does not reuse the same ID for a new appointment
	@Test
	void testAppointmentIdNotReused() {
		AppointmentService service = new AppointmentService();
		// Add an appointment, delete it, and then add another appointment
		service.addAppointment(getFutureDate(), "First appointment");
		service.deleteAppointment("0");
		service.addAppointment(getFutureDate(), "Second appointment");
		// Assert that the new appointment receives ID 1 and that the deleted one no longer exists
		assertTrue(service.appointmentExists("1"));
		assertFalse(service.appointmentExists("0"));
	}

	// UPDATE Test to make sure that appointments are sorted by date
	@Test 
	void testAppointmentsByDate() {

		AppointmentService service = new AppointmentService();
		// Create three dates with different times
		Date laterDate = Date.from(Instant.now().plusSeconds(259200));
		Date earlierDate = Date.from(Instant.now().plusSeconds(86400));
		Date middleDate = Date.from(Instant.now().plusSeconds(172800));
		// Add appointments with the created dates
		service.addAppointment(laterDate, "Later appointment");
		service.addAppointment(earlierDate, "Earlier appointment");
		service.addAppointment(middleDate, "Middle appointment");
		// Retrieve the sorted list of appointments and assert that they are in the correct order
		List<Appointment> sortedAppointments = service.appointmentsByDate();
		assertEquals(3, sortedAppointments.size());
		// Assert that the appointments are sorted by date in ascending order
		assertEquals("1", sortedAppointments.get(0).getAppointmentID());
		assertEquals("2", sortedAppointments.get(1).getAppointmentID());
		assertEquals("0", sortedAppointments.get(2).getAppointmentID());
	}

	// UPDATE Test to make sure that a deleted appointment can not be retrieved
	@Test 
	void testDeletedAppointmentCanNotBeRetrieved() {

		AppointmentService service = new AppointmentService();
		// Add an appointment and then delete it
		service.addAppointment(getFutureDate(), "Test");
		service.deleteAppointment("0");
		// Assert that trying to retrieve the deleted appointment throws an exception
		assertThrows(IllegalArgumentException.class, () ->
			service.getAppointment("0")
		);
	}
}
