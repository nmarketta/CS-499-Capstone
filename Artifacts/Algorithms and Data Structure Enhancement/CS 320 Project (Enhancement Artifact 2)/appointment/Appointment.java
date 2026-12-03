/*
 * Name: Nicholas Marketta
 * Date: June 10, 2025 (Updated: 11/14/2026)
 * Purpose: For creating and storing appointment information, 
 * specifically Appointment ID, Appointment Date, and description
 */
package appointment;

import java.util.Date;

public class Appointment {
	private final String appointmentID;
	private Date appointmentDate;
	private String description;

	//Constants for maximum character lengths
	private static final int maxAppointmentIDLength = 10;
	private static final int maxDescriptionLength = 50;

	//Constructor for storing appointment information
	public Appointment (String appointmentID, Date appointmentDate, String description) {
		
		this.appointmentID = validateAppointmentID(appointmentID);
		this.appointmentDate = validateAppointmentDate(appointmentDate);
		this.description = validateDescription(description);

	}

	//Appointment ID validation method
	private String validateAppointmentID(String appointmentID) {
        //Ensures appointment ID is not null and remains within 10 characters maximum
		if (appointmentID == null || appointmentID.isBlank() || appointmentID.length() > maxAppointmentIDLength) {
			throw new IllegalArgumentException("Invalid Appointment ID");
		}
		return appointmentID;
	}

	//Appointment Date validation method
	private Date validateAppointmentDate(Date appointmentDate) {
		//Ensures Appointment Date is not null
		if (appointmentDate == null) {
			throw new IllegalArgumentException("Appointment date can not be blank");
		}
		//Ensures Appointment Date is not in the past
		if (appointmentDate.before(new Date())) {
			throw new IllegalArgumentException("Appointment date can not be in the past");
		}
		//Defensive copy to prevent external modification of the appointment date
		return new Date(appointmentDate.getTime());
	}
		
	//Description validation method
	private String validateDescription(String description) {
		//Ensures description is not null
		if (description == null || description.isBlank()) {
			throw new IllegalArgumentException("Description can not be left blank");
		}
		//To prevent description from exceeding 50 characters
		if (description.length() > maxDescriptionLength) {
			throw new IllegalArgumentException("Description must be " + maxDescriptionLength + " characters or less");
		}
		return description;
	}
		
	//Accessors
	public String getAppointmentID() {
		return appointmentID;
	}
	public Date getAppointmentDate() {
		return new Date(appointmentDate.getTime());
	}
	public String getDescription() {
		return description;
	}
	
	//Mutators
	public void setAppointmentDate(Date appointmentDate) {
		this.appointmentDate = validateAppointmentDate(appointmentDate);
	}
	
	public void setDescription(String description) {
		this.description = validateDescription(description);
	}
}
