/*
 * Name: Nicholas Marketta
 * Date: May 27, 2025 (Updated: 11/14/2026)
 * Purpose: The task service holds the list of tasks.
 * They can be added, deleted and updated here.
 */
package task;

//UPDATE added Hash and Map imports to change data structure, kept ArrayList and List while adding Comparator for sorting function
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class TaskService {
	//UPDATE Changed Array List to a private HashMap for tasks
	private final Map<String, Task> tasks = new HashMap<>();

	//UPDATE set ID counter to private to protect from external modification
	private int currID = 0;
	
	//UPDTAE Function to add a new task to the HashMap
	public String addTask(String taskName, String description) {

		String stringID = Integer.toString(currID);
		Task task = new Task(stringID, taskName, description);
		//UPDATE Add the new task to the HashMap with the current ID number as the key
		tasks.put(stringID, task);
		//Increment ID number as each task is created to keep it unique
		++currID;
		return stringID;
	}

	//UPDATE added a sorting method using an array list from HashMap values that sorts by task name
	public List<Task> tasksByName() {

		List<Task> sortedTasks = new ArrayList<>(tasks.values());

		sortedTasks.sort(Comparator.comparing(Task::getTaskName, String.CASE_INSENSITIVE_ORDER));

		return sortedTasks;
	}

	//Function to validate a task ID
	private void validateTaskID(String taskID) {
		if (taskID == null || taskID.isBlank()) {
			throw new IllegalArgumentException("Task ID can not be blank");
		}
	}

	//Function to find a task using its ID
	private Task findTask(String taskID) {
		
		validateTaskID(taskID);
		//UPDATE changed from linear searching to using direct HashMap key-based retrieval
		Task task = tasks.get(taskID);

		if (task == null) {
			throw new IllegalArgumentException("Task ID does not exist");
		}
		return task;
	}
	
	//Function to delete a task from the list
	public void deleteTask(String taskID) {
		//UPDATE changed to use HashMap key-based retrieval for efficient lookup
		findTask(taskID);

		tasks.remove(taskID);
	}
	
	//Function for updating task name
	public void updateTaskName(String taskID, String taskName) {
		
		Task task = findTask(taskID);

		task.setTaskName(taskName);
	}
	
	//Function for updating description
	public void updateDescription(String taskID, String description) {
		
		Task task = findTask(taskID);

		task.setDescription(description);
	}

	//UPDATE added function to get an appointment from the HashMap using task ID as the key
	public Task getTask(String taskID) {

		return findTask(taskID);
	}

	//Function to check if a task ID exists
	public boolean taskExists(String taskID) {

		validateTaskID(taskID);
		//UPDATE simplified check using HashMap's containsKey() method
		return tasks.containsKey(taskID);
	}

	//Function to get the number of tasks
	public int getTaskCount() {
		//UPDATE changed collection reference to new HashMap
		return tasks.size();
	}
}
