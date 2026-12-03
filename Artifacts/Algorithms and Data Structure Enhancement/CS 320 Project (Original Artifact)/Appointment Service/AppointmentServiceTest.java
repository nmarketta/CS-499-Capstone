package tests;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.Assert.assertEquals;
import java.util.Calendar;
import java.util.Date;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import appointment.AppointmentService;

class AppointmentServiceTest {
	//clears Hash after each test to reset ID #
	@AfterEach
	void clearHash() throws Exception {
		AppointmentService.appointments.clear();
	}
	// Checking to see if add appointment function works properly
	@Test
	void testAddAppointment() {
		Calendar c = Calendar.getInstance();
		
		c.set(Calendar.MONTH, 01);
		c.set(Calendar.DATE, 05);
		c.set(Calendar.YEAR, 2026);
		
		Date date = c.getTime();
		String description = ("Testing addition of appointments");
		
		AppointmentService service = new AppointmentService();
		assertEquals(0, AppointmentService.appointments.size());
		service.addAppointment(date, description);
		assertTrue(AppointmentService.appointments.containsKey("0"));
		assertEquals(date, AppointmentService.appointments.get("0").getAppointmentDate());
		assertEquals(description, AppointmentService.appointments.get("0").getDescription());
	}
	//Adding appointments and deleting one to check if delete function works
	@Test
	void testDeleteAppointment() {
		Calendar c = Calendar.getInstance();
		
		c.set(Calendar.MONTH, 01);
		c.set(Calendar.DATE, 05);
		c.set(Calendar.YEAR, 2026);
		
		Date date = c.getTime();
		String description = ("Testing deletion of appointments");
		
		AppointmentService service = new AppointmentService();
		assertEquals(0, AppointmentService.appointments.size());
		service.addAppointment(date, description);
		service.addAppointment(date, description);
		service.addAppointment(date, description);
		assertEquals(3, AppointmentService.appointments.size());
		service.deleteAppointment("1");
		assertEquals(2, AppointmentService.appointments.size());
		assertFalse(AppointmentService.appointments.containsKey("1"));
		service.deleteAppointment("1");
		assertEquals(2, AppointmentService.appointments.size());
	}

}
