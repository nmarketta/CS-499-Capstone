/*
 * Name: Nicholas Marketta
 * Date: May 27, 2025
 * Purpose: The task service holds the list of tasks.
 * They can be added, deleted and updated here.
 */
package task;
import java.util.List;
import java.util.ArrayList;

public class TaskService {
	//Array list that will contain task info
	public static List<Task> taskList = new ArrayList<Task>();
	//Set first ID number in list to 0
	int currID = 0;
	
	//Function to add a new task to the list
	public void addTask(String taskName, String description) {
		String stringID = Integer.toString(currID);
		Task task = new Task(stringID, taskName, description);
		taskList.add(task.getTaskID(), task);
		//Increment ID number as each task is created to keep it unique
		++currID;
	}
	
	//Function to delete a task from the list
	public void deleteTask(String taskID) {
		int integerID = Integer.valueOf(taskID);
		
		for (int i = 0; i < TaskService.taskList.size(); i++) {
			if (TaskService.taskList.get(i).getTaskID() == integerID) {
				taskList.remove(i);
			}
		}
	}
	
	//Function for updating task name
	public void updateTaskName(String taskID, String taskName) {
		for (Task iter : taskList) {
			if(iter.getTaskID() == Integer.valueOf(taskID)) {
				iter.setTaskName(taskName);
			}
		}
	}
	
	//Function for updating description
	public void updateDescription(String taskID, String description) {
		for (Task iter : taskList) {
			if(iter.getTaskID() == Integer.valueOf(taskID)) {
				iter.setDescription(description);
			}
		}
	}

}
