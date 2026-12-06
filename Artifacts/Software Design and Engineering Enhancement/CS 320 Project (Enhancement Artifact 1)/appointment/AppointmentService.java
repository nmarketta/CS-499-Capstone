/*
 * Name: Nicholas Marketta
 * Date: June 10, 2025 
 * Purpose: The appointment service holds the list of appointments.
 * They can be added and deleted here.
 */
package appointment;

import java.util.HashMap;
import java.util.Date;
import java.util.Map;

public class AppointmentService {	
	// UPDATE Private HashMap for holding appointments using unique appointment IDs as keys
	private final Map<String, Appointment> appointments = new HashMap<>();

	// Set first ID number in list to 0
	// UPDATE Changed to private to prevent external modification of the current ID number
	private int currID = 0;
	
	// Function to add a new appointment to the hash map
	// UPDATE changed to String to return user confirmation of the appointment ID that was created
	public String addAppointment(Date appointmentDate, String description) {
		// Create a new appointment with the current ID number and the given date and description
		String stringID = Integer.toString(currID);
		Appointment appointment = new Appointment(stringID, appointmentDate, description);
		// Add the new appointment to the hash map with the current ID number as the key
		appointments.put(stringID, appointment);
		// Increment ID number as each appointment is created to keep it unique
		++currID;
		// UPDATE Return Appointment ID to give user confirmation of created appointment
		return stringID;
	}

	// UPDATE Added function to validate an appointment ID
	private void validateAppointmentID(String appointmentID) {
		if (appointmentID == null || appointmentID.isBlank()) {
			throw new IllegalArgumentException("Appointment ID can not be blank");
		}
	}
	
	// Function to delete an appointment from the hash map
	public void deleteAppointment(String appointmentID) {
		// UPDATE Validate appointment ID before attempting to delete
		validateAppointmentID(appointmentID);
		// UPDATE Added error handling to check if the appointment ID exists in the hash map before attempting to delete
		if(!appointments.containsKey(appointmentID)) {
			throw new IllegalArgumentException("Appointment ID does not exist");
		}
		appointments.remove(appointmentID);
	}

	// UPDATE Added function to get an appointment from the hash map
	public Appointment getAppointment(String appointmentID) {
		// Validate appointment ID before attempting to get the appointment
		validateAppointmentID(appointmentID);
		// Store appointment in a variable
		Appointment appointment = appointments.get(appointmentID);
		// Check if the appointment exists in the hash map
		if(appointment == null) {
			throw new IllegalArgumentException("Appointment ID does not exist");
		}
		// Return the appointment
		return appointment;
	}

	// UPDATE Added function to check if an appointment exists in the hash map
	public boolean appointmentExists(String appointmentID) {
		// Validate appointment ID before checking if it exists
		validateAppointmentID(appointmentID);
		// Return true if the appointment exists in the hash map, false otherwise
		return appointments.containsKey(appointmentID);
	}

	// UPDATE Added function to get the number of appointments in the hash map
	public int getAppointmentCount() {
		// Return the size of the hash map
		return appointments.size();
	}
}
