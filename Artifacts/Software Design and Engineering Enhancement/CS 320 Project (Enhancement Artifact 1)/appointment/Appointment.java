/*
 * Name: Nicholas Marketta
 * Date: June 10, 2025 
 * Purpose: For creating and storing appointment information, 
 * specifically Appointment ID, Appointment Date, and description
 */
package appointment;

// UPDATE removed unused import statement
import java.util.Date;

public class Appointment {
	private final String appointmentID;
	private Date appointmentDate;
	private String description;

	// UPDATE Added constants for maximum character lengths to maintain validation limits
	private static final int maxAppointmentIDLength = 10;
	private static final int maxDescriptionLength = 50;

	// Constructor for storing appointment information
	// UPDATE Validates appointment information to ensure invalid information cannot be assigned during creation
	public Appointment (String appointmentID, Date appointmentDate, String description) {
		// UPDATE Added validation methods for appointmentID, appointmentDate, and description to avoid duplicate validation logic in the mutators
		this.appointmentID = validateAppointmentID(appointmentID);
		this.appointmentDate = validateAppointmentDate(appointmentDate);
		this.description = validateDescription(description);

	}

	// UPDATE Appointment ID validation method
	private String validateAppointmentID(String appointmentID) {
        //Ensures appointment ID is not null, not blank, and remains within 10 characters maximum
		if (appointmentID == null || appointmentID.isBlank() || appointmentID.length() > maxAppointmentIDLength) {
			throw new IllegalArgumentException("Invalid Appointment ID");
		}
		return appointmentID;
	}

	// UPDATE Appointment Date validation method
	private Date validateAppointmentDate(Date appointmentDate) {
		// Ensures Appointment Date is not null
		if (appointmentDate == null) {
			throw new IllegalArgumentException("Appointment date can not be blank");
		}
		// Ensures Appointment Date is not in the past
		if (appointmentDate.before(new Date())) {
			throw new IllegalArgumentException("Appointment date can not be in the past");
		}
		// UPDATE Defensive copy to prevent external modification of the appointment date
		return new Date(appointmentDate.getTime());
	}
		
	// UPDATE Description validation method
	private String validateDescription(String description) {
		// Ensures description is not null or blank
		if (description == null || description.isBlank()) {
			throw new IllegalArgumentException("Description can not be left blank");
		}
		// To prevent description from exceeding 50 characters
		if (description.length() > maxDescriptionLength) {
			throw new IllegalArgumentException("Description must be " + maxDescriptionLength + " characters or less");
		}
		return description;
	}
		
	// Accessors
	// UPDATE Changed getAppointmentID() to return a String instead of an int to match the data type of appointmentID
	public String getAppointmentID() {
		return appointmentID;
	}
	// UPDATE Defensive copy to prevent external modification of the appointment date
	public Date getAppointmentDate() {
		return new Date(appointmentDate.getTime());
	}
	public String getDescription() {
		return description;
	}
	
	// Mutators
	// UPDATE Added validation methods for appointmentDate and description to avoid repetitive logic in the mutators
	public void setAppointmentDate(Date appointmentDate) {
		this.appointmentDate = validateAppointmentDate(appointmentDate);
	}
	
	public void setDescription(String description) {
		this.description = validateDescription(description);
	}
}
