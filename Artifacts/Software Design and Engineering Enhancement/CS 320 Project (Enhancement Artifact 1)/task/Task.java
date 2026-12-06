/*
 * Name: Nicholas Marketta
 * Date: May 27, 2025 
 * Purpose: For creating and storing task information, specifically
 * Task ID, name and description
 */
package task;

public class Task {
	private final String taskID;
	private String taskName;
	private String description;

	// UPDATE Added Constants for maximum character lengths to maintain validation limits
	private static final int maxTaskIDLength = 10;
	private static final int maxTaskNameLength = 20;
	private static final int maxDescriptionLength = 50;
	
	// Constructor for storing task information
	// UPDATE Validates task information to ensure invalid information cannot be assigned during creation
	public Task (String taskID, String taskName, String description) {
		 // UPDATE Added validation methods for taskID, taskName, and description to avoid duplicate validation logic in the mutators
		this.taskID = validateTaskID(taskID);
		this.taskName = validateTaskName(taskName);
		this.description = validateDescription(description);
	}

	// UPDATE Task ID validation method
	private String validateTaskID(String taskID) {
		// Ensures task ID is not null, not blank, and remains within 10 character maximum
		if (taskID == null || taskID.isBlank() || taskID.length() > maxTaskIDLength) {
			throw new IllegalArgumentException("Invalid Task ID");
		}
		return taskID;
	}
	
	// UPDATE Task name validation method
	private String validateTaskName(String taskName) {
		//Ensures task name is not null or blank
		if (taskName == null || taskName.isBlank()) {
			throw new IllegalArgumentException("Task name can not be blank");
		}
		// To prevent task name from exceeding 20 characters
		if (taskName.length() > maxTaskNameLength) {
			throw new IllegalArgumentException("Task name must be " + maxTaskNameLength + " characters or less");
		}
		return taskName;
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
	// UPDATE Changed getTaskID() to return a String instead of an int to match the data type of taskID
	public String getTaskID() {
		return taskID;
	}
	
	public String getTaskName() {
		return taskName;
	}
	
	public String getDescription() {
		return description;
	}
	
	// Mutators
	// UPDATE Added validation methods for taskName and description to avoid duplicate validation logic in the mutators
	public void setTaskName(String taskName) {
		this.taskName = validateTaskName(taskName);
	}
	
	public void setDescription(String description) {
		this.description = validateDescription(description);
	}
}
