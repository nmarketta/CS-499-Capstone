/*
 * Name: Nicholas Marketta
 * Date: May 27, 2025 
 * Purpose: The task service manages the list of tasks.
 * They can be added, deleted and updated here.
 */
package task;

import java.util.List;
import java.util.ArrayList;

public class TaskService {
	// UPDATE Private Array List that will contain tasks for addition, retrieval, updates, and removal
	private final List<Task> taskList = new ArrayList<>();
	//Set first ID number in list to 0
	// UPDATE Changed to private to prevent external modification of the current ID number
	private int currID = 0;
	
	// Function to add a new task to the list
	// UPDATE changed to String to return user confirmation of the task ID that was created
	public String addTask(String taskName, String description) {
		// Create a new task with the current ID number and the given task name and description
		String stringID = Integer.toString(currID);
		Task task = new Task(stringID, taskName, description);
		// Add the new task to the list
		taskList.add(task);
		//Increment ID number as each task is created to keep it unique
		++currID;
		// UPDATE Return Task ID to give user confirmation of created task
		return stringID;
	}

	// UPDATE Added function to validate a task ID
	private void validateTaskID(String taskID) {
		if (taskID == null || taskID.isBlank()) {
			throw new IllegalArgumentException("Task ID can not be blank");
		}
	}

	// UPDATE Added function to find a task using its ID so that search and validation logic can be reused
	private Task findTask(String taskID) {
		// Validate task ID before attempting to find the task
		validateTaskID(taskID);
		// Check if the task exists in the list and return it if so
		for (Task task : taskList) {
			if (task.getTaskID().equals(taskID)) {
				return task;
			}
		}
		// Otherwise, throw an exception
		throw new IllegalArgumentException("Task ID does not exist");
	}
	
	// Function to delete a task from the list
	public void deleteTask(String taskID) {
		// UPDATE Use new findTask method to avoid duplicate search logic
		Task task = findTask(taskID);
		// Remove the task from the list
		taskList.remove(task);
	}
	
	// Function for updating task name
	public void updateTaskName(String taskID, String taskName) {
		// UPDATE Use new findTask method to avoid duplicate search logic
		Task task = findTask(taskID);
		// Use setter method to validate and update task name
		task.setTaskName(taskName);
	}
	
	// Function for updating description
	public void updateDescription(String taskID, String description) {
		// UPDATE Use new findTask method to avoid duplicate search logic
		Task task = findTask(taskID);
		// Use setter method to validate and update description
		task.setDescription(description);
	}

	// UPDATE Added function to get a task from the list
	public Task getTask(String taskID) {

		return findTask(taskID);
	}

	// UPDATE Added function to check if a task ID exists in the list
	public boolean taskExists(String taskID) {
		// Validate task ID before attempting to find the task
		validateTaskID(taskID);
		// Check if the task exists in the list and return true if so
		for (Task task : taskList) {
			if (task.getTaskID().equals(taskID)) {
				return true;
			}
		}
		// Otherwise, return false
		return false;
	}

	// UPDATE Added function to get the number of tasks in the list
	public int getTaskCount() {
		// Return the size of the task list
		return taskList.size();
	}
}
