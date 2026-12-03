/*
 * Name: Nicholas Marketta
 * Date: June 10, 2025
 * Purpose: For creating and storing appointment information, 
 * specifically Appointment ID, Appointment Date, and description
 */
package appointment;

import java.util.Date;
import java.util.Calendar;

public class Appointment {
	private final String appointmentID;
	private Date appointmentDate;
	private String description;
	
	//Constructor for storing appointment information
	public Appointment (String appointmentID, Date appointmentDate, String description) {
		/*
		 * Appointment ID
		 */
		//Ensures appointment ID is not null and remains within 10 characters maximum
		if (appointmentID == null || appointmentID.length() > 10) {
			throw new IllegalArgumentException("Invalid Appointment ID");
		}
		else {
			this.appointmentID = appointmentID;
		}
		/*
		 * Appointment Date
		 */
		//Ensures Appointment Date is not null
		if (appointmentDate == null) {
			throw new IllegalArgumentException("Appointment date can not be blank");
		}
		//Ensures Appointment Date is not in the past
		else if (appointmentDate.before(new Date())) {
			throw new IllegalArgumentException("Appointment date can not be in the past");
		}
		else {
			this.appointmentDate = appointmentDate;
		}
		/*
		 * Description
		 */
		//Ensures description is not null
		if (description == null || description.isEmpty()) {
			throw new IllegalArgumentException("Description can not be left blank");
		}
		//To prevent description from exceeding 50 characters
		else if (description.length() > 50) {
			throw new IllegalArgumentException("Description must be 50 characters or less");
		}
		else {
			this.description = description;
		}
	}
	
	//Accessors
	public int getAppointmentID() {
		return Integer.valueOf(appointmentID);
	}
	public Date getAppointmentDate() {
		return appointmentDate;
	}
	public String getDescription() {
		return description;
	}
	
	//Mutators
	public void setAppointmentDate(Date appointmentDate) {
		//Ensures Appointment Date is not null
				if (appointmentDate == null) {
					throw new IllegalArgumentException("Appointment date can not be blank");
				}
				//Ensures Appointment Date is not in the past
				else if (appointmentDate.before(new Date())) {
					throw new IllegalArgumentException("Appointment date can not be in the past");
				}
				else {
					this.appointmentDate = appointmentDate;
				}
	}
	
	public void setDescription(String description) {
		//Ensures description is not null
				if (description == null || description.isEmpty()) {
					throw new IllegalArgumentException("Description can not be left blank");
				}
				//To prevent description from exceeding 50 characters
				else if (description.length() > 50) {
					throw new IllegalArgumentException("Description must be 50 characters or less");
				}
				else {
					this.description = description;
				}
	}

}
