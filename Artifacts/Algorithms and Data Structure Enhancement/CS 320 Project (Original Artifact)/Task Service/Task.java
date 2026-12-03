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
	
	//Constructor for storing task information
	public Task (String taskID, String taskName, String description) {
		/*
		 * Task ID
		 */
		//Ensures task ID is not null and remains within 10 character maximum
		if (taskID == null || taskID.length() > 10) {
			throw new IllegalArgumentException("Invalid Task ID");
		}
		else {
			this.taskID = taskID;
		}
		/*
		 * Task Name
		 */
		//Ensures task name is not null
		if (taskName == null || taskName.isEmpty()) {
			throw new IllegalArgumentException("Task name can not be blank");
		}
		//To prevent task name from exceeding 20 characters
		else if (taskName.length() > 20) {
			throw new IllegalArgumentException("Task name must be 20 characters or less");
		}
		else {
			this.taskName = taskName;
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
	public int getTaskID() {
		return Integer.valueOf(taskID);
	}
	
	public String getTaskName() {
		return taskName;
	}
	
	public String getDescription() {
		return description;
	}
	
	//Mutators
	public void setTaskName(String taskName) {
		//Ensures task name is not null
		if (taskName == null || taskName.isEmpty()) {
			throw new IllegalArgumentException("Task name can not be blank");
		}
		//To prevent task name from exceeding 20 characters
		else if (taskName.length() > 20) {
			throw new IllegalArgumentException("Task name must be 20 characters or less");
		}
		else {
			this.taskName = taskName;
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
