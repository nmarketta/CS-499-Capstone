/*
 * Name: Nicholas Marketta
 * Date: May 27, 2025 
 * Purpose: The task service holds the list of tasks.
 * They can be added, deleted and updated here.
 */
package task;

// UPDATE added Hash and Map imports to change data structure, kept ArrayList and List while adding Comparator for sorting function
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class TaskService {
	// UPDATE Changed Array List to a private HashMap for tasks
	private final Map<String, Task> tasks = new HashMap<>();

	// Set first ID number in list to 0
	// UPDATE Changed to private to prevent external modification of the current ID number
	private int currID = 0;
	
	// UPDATE method to add a new task to the HashMap
	public String addTask(String taskName, String description) {
		// Create a new task with the current ID number and the given task name and description
		String stringID = Integer.toString(currID);
		Task task = new Task(stringID, taskName, description);
		// UPDATE Add the new task to the HashMap with the current ID number as the key
		tasks.put(stringID, task);
		// Increment ID number as each task is created to keep it unique
		++currID;
		// Return Task ID to give user confirmation of created task
		return stringID;
	}

	// UPDATE Added a sorting method using an array list from HashMap values that sorts by task name
	public List<Task> tasksByName() {
		// Create an ArrayList containing the tasks from the HashMap
		List<Task> sortedTasks = new ArrayList<>(tasks.values());
		// Sort tasks alphabetically by name using getTaskName method as sorting criteria, with String.CASE_INSENSITIVE_ORDER to ensure that capitalization does not affect sorting order
		sortedTasks.sort(Comparator.comparing(Task::getTaskName, String.CASE_INSENSITIVE_ORDER));
		// Return list
		return sortedTasks;
	}

	// UPDATE Added method to validate a task ID
	private void validateTaskID(String taskID) {
		// Checks whether the ID is null or blank, throwing IllegalArgumentException if so
		if (taskID == null || taskID.isBlank()) {
			throw new IllegalArgumentException("Task ID can not be blank");
		}
	}

	// UPDATE Added method to find a task using its ID so that search and validation logic can be reused
	private Task findTask(String taskID) {
		// Validate task ID before attempting to find the task
		validateTaskID(taskID);
		// UPDATE changed from linear searching to using direct HashMap key-based retrieval
		Task task = tasks.get(taskID);
		// If taskID is not found, throw IllegalArgumentException
		if (task == null) {
			throw new IllegalArgumentException("Task ID does not exist");
		}
		// If taskID is found, return task
		return task;
	}
	
	// Function to delete a task from the list
	public void deleteTask(String taskID) {
		// UPDATE changed to use HashMap key-based retrieval for efficient lookup
		findTask(taskID);
		// Remove task from the HashMap
		tasks.remove(taskID);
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

	// UPDATE Added method to get a task from the HashMap using task ID as the key
	public Task getTask(String taskID) {

		return findTask(taskID);
	}

	// UPDATE Added method to check if a task ID exists
	public boolean taskExists(String taskID) {
		// Validate task ID before checking if it exists
		validateTaskID(taskID);
		// UPDATE simplified check using HashMap's containsKey() method
		return tasks.containsKey(taskID);
	}

	// UPDATE Added method to get the number of tasks stored in the HashMap
	public int getTaskCount() {
		// UPDATE changed collection reference to new HashMap
		return tasks.size();
	}
}
