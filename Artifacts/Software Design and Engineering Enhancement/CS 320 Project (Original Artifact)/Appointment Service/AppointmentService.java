/*
 * Name: Nicholas Marketta
 * Date: June 10, 2025
 * Purpose: The appointment service holds the list of appointments.
 * They can be added and deleted here.
 */
package appointment;
import java.util.HashMap;
import java.util.Date;

public class AppointmentService {
	//Set first ID number in list to 0
	int currID = 0;
	
	//Hash Map for holding appointments
	public static HashMap<String, Appointment> appointments = new HashMap<String, Appointment>();
	
	//Function to add a new appointment to the hash map
	public void addAppointment(Date appointmentDate, String description) {
		String stringID = Integer.toString(currID);
		Appointment appointment = new Appointment(stringID, appointmentDate, description);
		appointments.put(stringID, appointment);
		// Increment ID number as each appointment is created to keep it unique
		++currID;
	}
	
	//Function to delete an appointment from the hash map
	public void deleteAppointment(String appointmentID) {
		if(appointments.containsKey(appointmentID)) {
			appointments.remove(appointmentID);
		}
	}

}
