/*
 * Name: Nicholas Marketta
 * Date: June 10, 2025 (Updated: 11/14/2026)
 * Purpose: The appointment service holds the list of appointments.
 * They can be added and deleted here.
 */
package appointment;

//UPDATE added ArrayList, Comparator and List imports to create a sorting function
import java.util.HashMap;
import java.util.Date;
import java.util.Map;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class AppointmentService {	
	//Private HashMap for holding appointments
	private final Map<String, Appointment> appointments = new HashMap<>();

	//UPDATE set ID counter to private to protect from external modification
	private int currID = 0;
	
	//Function to add a new appointment to the HashMap
	public String addAppointment(Date appointmentDate, String description) {
		//Create a new appointment with the current ID number and the given date and description
		String stringID = Integer.toString(currID);
		Appointment appointment = new Appointment(stringID, appointmentDate, description);
		//Add the new appointment to the HashMap with the current ID number as the key
		appointments.put(stringID, appointment);
		// Increment ID number as each appointment is created to keep it unique
		++currID;

		return stringID;
	}

	//UPDATE added a sorting method using an array list from HashMap values that sorts by date
	public List<Appointment> appointmentsByDate() {

		 List<Appointment> sortedAppointments = new ArrayList<>(appointments.values());

		 sortedAppointments.sort(Comparator.comparing(Appointment::getAppointmentDate));

		 return sortedAppointments;
	}

	//Function to validate an appointment ID
	private void validateAppointmentID(String appointmentID) {
		if (appointmentID == null || appointmentID.isBlank()) {
			throw new IllegalArgumentException("Appointment ID can not be blank");
		}
	}
	
	//Function to delete an appointment from the HashMap
	public void deleteAppointment(String appointmentID) {

		validateAppointmentID(appointmentID);

		if(!appointments.containsKey(appointmentID)) {
			throw new IllegalArgumentException("Appointment ID does not exist");
		}
		appointments.remove(appointmentID);
	}

	//UPDATE added function to get an appointment from the HashMap using appointment ID as the key
	public Appointment getAppointment(String appointmentID) {

		validateAppointmentID(appointmentID);

		Appointment appointment = appointments.get(appointmentID);

		if(appointment == null) {
			throw new IllegalArgumentException("Appointment ID does not exist");
		}
		return appointment;
	}

	//Function to check if an appointment ID exists in the HashMap
	public boolean appointmentExists(String appointmentID) {

		validateAppointmentID(appointmentID);

		return appointments.containsKey(appointmentID);
	}

	//Function to get the number of appointments in the HashMap
	public int getAppointmentCount() {
		return appointments.size();
	}
}
