/*
 * Name: Nicholas Marketta
 * Date: June 10, 2025
 * Purpose: The appointment service holds the list of appointments.
 * They can be added and deleted here.
 */
package appointment;

// UPDATE added ArrayList, Comparator and List imports to create a sorting function
import java.util.HashMap;
import java.util.Date;
import java.util.Map;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class AppointmentService {	
	// UPDATE Private HashMap for holding appointments using unique appointment IDs as keys
	private final Map<String, Appointment> appointments = new HashMap<>();

	// UPDATE Set the ID counter to private to prevent external modification
	private int currID = 0;
	
	// Method to add a new appointment to the HashMap
	// UPDATE changed to String to return user confirmation of the appointment ID that was created
	public String addAppointment(Date appointmentDate, String description) {
		// Create a new appointment with the current ID number and the given date and description
		String stringID = Integer.toString(currID);
		Appointment appointment = new Appointment(stringID, appointmentDate, description);
		//Add the new appointment to the HashMap with the current ID number as the key
		appointments.put(stringID, appointment);
		// Increment ID number as each appointment is created to keep it unique
		++currID;
		// UPDATE Return Appointment ID to give user confirmation of created appointment
		return stringID;
	}

	// UPDATE added a sorting method using an array list from HashMap values that sorts by date
	public List<Appointment> appointmentsByDate() {
		// Create an ArrayList containing the appointments from the HashMap
		List<Appointment> sortedAppointments = new ArrayList<>(appointments.values());
		// Sort by appointment date in ascending order using the getAppointmentDate method as the sorting criteria
		sortedAppointments.sort(Comparator.comparing(Appointment::getAppointmentDate));
		// Return list 
		return sortedAppointments;
	}

	// UPDATE Added method to validate an appointment ID
	private void validateAppointmentID(String appointmentID) {
		// Checks whether the ID is null or blank, throwing IllegalArgumentException if so
		if (appointmentID == null || appointmentID.isBlank()) {
			throw new IllegalArgumentException("Appointment ID can not be blank");
		}
	}
	
	// Function to delete an appointment from the HashMap
	public void deleteAppointment(String appointmentID) {
		// UPDATE Validate appointment ID before attempting to delete
		validateAppointmentID(appointmentID);
		// UPDATE Added error handling to check if the appointment ID exists in the hash map before attempting to delete
		if(!appointments.containsKey(appointmentID)) {
			throw new IllegalArgumentException("Appointment ID does not exist");
		}
		// Remove the appointment from the HashMap
		appointments.remove(appointmentID);
	}

	// UPDATE added function to get an appointment from the HashMap using appointment ID as the key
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

	// UPDATE Added function to check if an appointment ID exists in the HashMap
	public boolean appointmentExists(String appointmentID) {
		// Validate appointment ID before checking if it exists
		validateAppointmentID(appointmentID);
		// Return true if the HashMap contains the appointment ID, false if not found
		return appointments.containsKey(appointmentID);
	}

	// UPDATE Added function to get the number of appointments in the HashMap
	public int getAppointmentCount() {
		// Return the size of the hash map
		return appointments.size();
	}
}
