/*
 * Name: Nicholas Marketta
 * Date: June 10, 2025 (Updated: 11/15/2026)
 * Purpose: Unit test for testing the appointment service class
 */
package tests;

import static org.junit.jupiter.api.Assertions.*;
import java.time.Instant;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;

import appointment.Appointment;
import appointment.AppointmentService;

class AppointmentServiceTest {
	
	//For testing purposes, this method will return a date that is in the future
	private Date getFutureDate() {
		return Date.from(Instant.now().plusSeconds(86400));
	}

	//Test to see if add appointment function works properly
	@Test
	void testAddAppointment() {
		
		AppointmentService service = new AppointmentService();

		Date date = getFutureDate();
		String description = "Testing adding appointments";
		String appointmentID = service.addAppointment(date, description);

		assertEquals("0", appointmentID);
		assertEquals(1, service.getAppointmentCount());
		assertTrue(service.appointmentExists("0"));

		Appointment appointment = service.getAppointment("0");

		assertEquals(date, appointment.getAppointmentDate());
		assertEquals(description, appointment.getDescription());
	}

	//Test to make sure appointment ID can not be null when deleting
	@Test 
	void testDeleteAppointmentIdNull() {
		AppointmentService service = new AppointmentService();

		assertThrows(IllegalArgumentException.class, () -> 
			service.deleteAppointment(null)
		);
	}

	//Test to make sure appointment ID can not be blank when deleting
	@Test
	void testDeleteAppointmentIdBlank() {
		AppointmentService service = new AppointmentService();

		assertThrows(IllegalArgumentException.class, () -> 
			service.deleteAppointment(" ")
		);
	}

	//Test to make sure an appointment can be found
	@Test 
	void testGetAppointment() {
		AppointmentService service = new AppointmentService();

		Date date = getFutureDate();
		String description = "Testing getting appointments";
		
		service.addAppointment(date, description);

		Appointment appointment = service.getAppointment("0");

		assertEquals("0", appointment.getAppointmentID());
		assertEquals(date, appointment.getAppointmentDate());
		assertEquals(description, appointment.getDescription());
	}

	//Test to make sure looking up an appointment that does not exist throws an exception
	@Test
	void testGetAppointmentNotFound() {
		AppointmentService service = new AppointmentService();

		assertThrows(IllegalArgumentException.class, () -> 
			service.getAppointment("3")
		);
	}

	//Test to make sure appointment ID can not be null when looking up an appointment
	@Test
	void testGetAppointmentIdNull() {
		AppointmentService service = new AppointmentService();

		assertThrows(IllegalArgumentException.class, () -> 
			service.getAppointment(null)
		);
	}

	//Test to make sure appointment ID can not be blank when looking up an appointment
	@Test
	void testGetAppointmentIdBlank() {
		AppointmentService service = new AppointmentService();

		assertThrows(IllegalArgumentException.class, () -> 
			service.getAppointment(" ")
		);
	}

	//Test to make sure appoinment exists function works properly
	@Test
	void testAppointmentExists() {
		AppointmentService service = new AppointmentService();

		service.addAppointment(getFutureDate(), "Testing appointment exists function");

		assertTrue(service.appointmentExists("0"));
		assertFalse(service.appointmentExists("1"));
	}

	//Test to make sure appointment exists function throws exception when ID is null
	@Test
	void testAppointmentExistsIdNull() {
		AppointmentService service = new AppointmentService();

		assertThrows(IllegalArgumentException.class, () -> 
			service.appointmentExists(null)
		);
	}

	//Test to make sure appointment exists function throws exception when ID is blank
	@Test
	void testAppointmentExistsIdBlank() {
		AppointmentService service = new AppointmentService();

		assertThrows(IllegalArgumentException.class, () -> 
			service.appointmentExists(" ")
		);
	}

	//Test to make sure appointment count function works properly
	@Test
	void testAppointmentCount() {
		AppointmentService service = new AppointmentService();

		assertEquals(0, service.getAppointmentCount());

		service.addAppointment(getFutureDate(), "New appointment");
		assertEquals(1, service.getAppointmentCount());

		service.addAppointment(getFutureDate(), "Another appointment");
		assertEquals(2, service.getAppointmentCount());

		service.deleteAppointment("0");
		assertEquals(1, service.getAppointmentCount());
	}

	//Test to ensure deleting an appointment does not reuse the same ID for a new appointment
	@Test
	void testAppointmentIdNotReused() {
		AppointmentService service = new AppointmentService();

		service.addAppointment(getFutureDate(), "First appointment");
		service.deleteAppointment("0");
		service.addAppointment(getFutureDate(), "Second appointment");

		assertTrue(service.appointmentExists("1"));
		assertFalse(service.appointmentExists("0"));
	}

	//UPDATE Test to make sure that appointments are sorted by date
	@Test 
	void testAppointmentsByDate() {

		AppointmentService service = new AppointmentService();

		Date laterDate = Date.from(Instant.now().plusSeconds(259200));
		Date earlierDate = Date.from(Instant.now().plusSeconds(86400));
		Date middleDate = Date.from(Instant.now().plusSeconds(172800));

		service.addAppointment(laterDate, "Later appointment");
		service.addAppointment(earlierDate, "Earlier appointment");
		service.addAppointment(middleDate, "Middle appointment");

		List<Appointment> sortedAppointments = service.appointmentsByDate();
		assertEquals(3, sortedAppointments.size());

		assertEquals("1", sortedAppointments.get(0).getAppointmentID());
		assertEquals("2", sortedAppointments.get(1).getAppointmentID());
		assertEquals("0", sortedAppointments.get(2).getAppointmentID());
	}

	//UPDATE Test to make sure that a deleted appointment can not be retrieved
	@Test 
	void testDeletedAppointmentCanNotBeRetrieved() {

		AppointmentService service = new AppointmentService();

		service.addAppointment(getFutureDate(), "Test");
		service.deleteAppointment("0");

		assertThrows(IllegalArgumentException.class, () ->
			service.getAppointment("0")
		);
	}
}
