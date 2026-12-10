/*
 * Name: Nicholas Marketta
 * Date: May 27, 2025 
 * Purpose: Unit test for testing the task service class
 */
package tests;

// UPDATE Removed unused import statements
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

import task.Task;
import task.TaskService;

// UPDATE Removed @AfterEach cleanup method and direct list access, using a separate TaskService instance for each test case instead
class TaskServiceTest {

	// UPDATE Added helper method to create a task for testing purposes
	private String testTask(TaskService service) {
		return service.addTask("Test", "Test description");
	}
	
	// Tests to see that tasks are being added correctly into the array list
	@Test
	void testAddTask() {
		// Create a new instance of TaskService and check that the task count is initially 0
		TaskService service = new TaskService();
		assertEquals(0, service.getTaskCount());
		// Add a task to the list, check that the task count is updated, and check that the task exists
		String taskID = service.addTask("Test", "Testing addition of task to list");
		assertEquals("0", taskID);
		assertEquals(1, service.getTaskCount());
		assertTrue(service.taskExists("0"));
		// Retrieve the task and check that the task information is correct
		Task task = service.getTask("0");
		assertEquals("0", task.getTaskID());
		assertEquals("Test", task.getTaskName());
		assertEquals("Testing addition of task to list", task.getDescription());
	}

	// UPDATE Added test to make sure that unique IDs are generated for each task added
	@Test
	void testUniqueTaskIDs() {
		// Create a new instance of TaskService
		TaskService service = new TaskService();
		// Add three tasks to the list
		String taskID1 = testTask(service);
		String taskID2 = service.addTask("Test2", "Second Task");
		String taskID3 = service.addTask("Task3", "Third Task");
		// Check that the task IDs are unique and that the task count is correct
		assertEquals("0", taskID1);
		assertEquals("1", taskID2);
		assertEquals("2", taskID3);
		assertEquals(3, service.getTaskCount());
	}

	// Test to make sure that deleting task works corectly
	@Test
	void testDeleteTask() {
		// Create a new instance of TaskService
		TaskService service = new TaskService();
		// Add a task and check the task count
		testTask(service);
		assertEquals(1, service.getTaskCount());
		// Add two more tasks and check the task count
		testTask(service);
		testTask(service);
		assertEquals(3, service.getTaskCount());
		// Delete a task, check that the task count is updated and that the task no longer exists
		service.deleteTask("1");
		assertEquals(2, service.getTaskCount());
		assertFalse(service.taskExists("1"));
	}

	// UPDATE Added test to make sure that deleting a task that does not exist trows an exception
	@Test void testDeleteNonExistentTask() {

		TaskService service = new TaskService();
		// Add three tasks to the list
		testTask(service);
		testTask(service);
		testTask(service);
		assertEquals(3, service.getTaskCount());
		// Throws IllegalArgumentException when trying to delete a task that does not exist
		assertThrows(IllegalArgumentException.class, () ->
			service.deleteTask("5")
		);
	}

	// UPDATED Added test to make sure that deleting a task ID that is null throws an exception
	@Test
	void testDeleteNullTaskID() {
		
		TaskService service = new TaskService();
		// Throws IllegalArgumentException when trying to delete a task with a null task ID
		assertThrows(IllegalArgumentException.class, () -> 
			service.deleteTask(null)
		);
	}

	// UPDATED Added test to make sure that deleting a task ID that is blank throws an exception
	@Test
	void testDeleteBlankTaskID() {

		TaskService service = new TaskService();
		// Throws IllegalArgumentException when trying to delete a task with a blank task ID
		assertThrows(IllegalArgumentException.class, () -> 
			service.deleteTask(" ")
		);
	}

	// UPDATE Added test to make sure that a task can be found correctly
	@Test
	void testGetTask() {

		TaskService service = new TaskService();
		// Add a task and check that the task count is updated
		testTask(service);
		assertEquals(1, service.getTaskCount());
		// Retrieve the task and check that the task information is correct
		Task task = service.getTask("0");
		assertEquals("0", task.getTaskID());
		assertEquals("Test", task.getTaskName());
		assertEquals("Test description", task.getDescription());
	}

	// UPDATE Added test to make sure that getting a task that does not exist throws an exception
	@Test void testGetNonExistentTask() {

		TaskService service = new TaskService();
		// Add three tasks to the list
		testTask(service);
		testTask(service);
		testTask(service);
		assertEquals(3, service.getTaskCount());
		// Throws IllegalArgumentException when trying to get a task that does not exist
		assertThrows(IllegalArgumentException.class, () ->
			service.getTask("5")
		);
	}

	// UPDATE Added test to make sure that getting a task ID that is null throws an exception
	@Test
	void testGetNullTaskID() {

		TaskService service = new TaskService();
		// Throws IllegalArgumentException when trying to get a task with a null task ID
		assertThrows(IllegalArgumentException.class, () -> 
			service.getTask(null)
		);
	}

	//UPDATE Added test to make sure that getting a task ID that is blank throws an exception
	@Test
	void testGetBlankTaskID() {

		TaskService service = new TaskService();
		// Throws IllegalArgumentException when trying to get a task with a blank task ID
		assertThrows(IllegalArgumentException.class, () -> 
			service.getTask(" ")
		);
	}

	//UPDATE Added test to make sure task exists function works properly
	@Test
	void testTaskExists() {
		
		TaskService service = new TaskService();
		// Add a task and check that the task exists
		testTask(service);
		assertTrue(service.taskExists("0"));
		assertFalse(service.taskExists("1"));
	}

	//UPDATE Added test to make sure that null task ID throws exception when checking if task exists
	@Test
	void testTaskExistsNullTaskID() {

		TaskService service = new TaskService();
		// Throws IllegalArgumentException when trying to check if a task exists with a null task ID
		assertThrows(IllegalArgumentException.class, () -> 
			service.taskExists(null)
		);
	}

	// UPDATE Added test to make sure that blank task ID throws exception when checking if task exists
	@Test
	void testTaskExistsBlankTaskID() {

		TaskService service = new TaskService();
		// Throws IllegalArgumentException when trying to check if a task exists with a blank task ID
		assertThrows(IllegalArgumentException.class, () -> 
			service.taskExists(" ")
		);
	}

	// Test to make sure updating task name works properly
	@Test
	void testUpdateTaskName() {
	
		TaskService service = new TaskService();
		testTask(service);
		// Check that the task name is correct, update the task name, and check that the task name is updated
		assertEquals("Test", service.getTask("0").getTaskName());
		service.updateTaskName("0", "Updated Name");
		assertEquals("Updated Name", service.getTask("0").getTaskName());
	}

	// UPDATE Added test to make sure invalid task name updates throw exception
	@Test 
	void testUpdateInvalidTaskName() {

		TaskService service = new TaskService();
		testTask(service);
		// Used String.repeat() to create a long name that exceeds the maximum length of 20 characters
		String longName = "M".repeat(21);
		// Throws IllegalArgumentException when trying to update a task name with a blank, null, or long name
		assertThrows(IllegalArgumentException.class, () -> 
			service.updateTaskName("0", " ")
		);

		assertThrows(IllegalArgumentException.class, () -> 
			service.updateTaskName("0", null)
		);

		assertThrows(IllegalArgumentException.class, () ->
			service.updateTaskName("0", longName)
		);
		// Check that the task name has not been modified
		assertEquals("Test", service.getTask("0").getTaskName());
	}
	
	// Test to make sure updating description works properly
	@Test
	void testUpdateDescription() {
		
		TaskService service = new TaskService();
		testTask(service);
		// Check that the task description is correct, update the task description, and check that the task description is updated
		assertEquals("Test description", service.getTask("0").getDescription());
		service.updateDescription("0", "Updated Description");
		assertEquals("Updated Description", service.getTask("0").getDescription());
	}

	// UPDATE Added test to make sure invalid task description updates throw exception
	@Test 
	void testUpdateInvalidTaskDescription() {

		TaskService service = new TaskService();
		testTask(service);
		// Used String.repeat() to create a long description that exceeds the maximum length of 50 characters
		String longDescription = "M".repeat(51);
		// Throws IllegalArgumentException when trying to update a task description with a blank, null, or long description
		assertThrows(IllegalArgumentException.class, () -> 
			service.updateDescription("0", " ")
		);

		assertThrows(IllegalArgumentException.class, () -> 
			service.updateDescription("0", null)
		);

		assertThrows(IllegalArgumentException.class, () ->
			service.updateDescription("0", longDescription)
		);
		// Check that the task description has not been modified
		assertEquals("Test description", service.getTask("0").getDescription());
	}

	// UPDATE Added test to make sure updating a task that doesn't exist throws an exception
	@Test
	void testUpdateNonExistentTask() {

		TaskService service = new TaskService();
		// Throws IllegalArgumentException when trying to update a task that does not exist
		assertThrows(IllegalArgumentException.class, () ->
			service.updateTaskName("3", "New Task")
		);

		assertThrows(IllegalArgumentException.class, () ->
			service.updateDescription("3", "New Description")
		);
	}

	// UPDATE Added test to make sure contact count function updates correctly
	@Test 
	void testGetTaskCount() {

		TaskService service = new TaskService();
		// Check that task count is empty
		assertEquals(0, service.getTaskCount());
		// Add a task to list and check that count is updated to 1
		testTask(service);
		assertEquals(1, service.getTaskCount());
		// Add a task to list and check that count is updated to 2
		testTask(service);
		assertEquals(2, service.getTaskCount());
		// Delete a task from the list and check that count is updated to 1
		service.deleteTask("0");
		assertEquals(1, service.getTaskCount());
	}

	// UPDATE Added test to make sure deleting a task does not reuse its ID for new task
	@Test 
	void testTaskIdNotReused() {

		TaskService service = new TaskService();
		// Create a task, add it to the list, and delete it
		service.addTask("Test", "Test description");
		service.deleteTask("0");
		// Create a new task
		String newTask = service.addTask("New test", "New description");
		// Assert that the new task's ID is unique from the deleted task and check to make sure that the old one no longer exists
		assertEquals("1", newTask);
		assertTrue(service.taskExists("1"));
		assertFalse(service.taskExists("0"));
	}

	//UPDATE Test to make sure that tasks are sorted alphabetically by task name
	@Test void testTasksByName() {

		TaskService service = new TaskService();
		// Create three unique tasks
		service.addTask("Restock", "Last Task");
		service.addTask("Clean", "First Task");
		service.addTask("Inspection", "Middle Task");
		// Retrieve the sorted list of tasks and assert that they are in the correct order
		List<Task> sortedTasks = service.tasksByName();
		assertEquals(3, sortedTasks.size());
		// Assert that the tasks are sorted by task name in ascending order
		assertEquals("Clean", sortedTasks.get(0).getTaskName());
		assertEquals("Inspection", sortedTasks.get(1).getTaskName());
		assertEquals("Restock", sortedTasks.get(2).getTaskName());
	}

	// UPDATE Test to make sure that sorting is case-insensitive for tasks
	@Test void testSortTasksCaseInsensitive() {

		TaskService service = new TaskService();
		// Create three unique tasks, mixing upper and lower case characters
		service.addTask("restock", "Last Task");
		service.addTask("CLEAN", "First Task");
		service.addTask("InSpEcTiOn", "Middle Task");
		// Retrieve the sorted list of tasks
		List<Task> sortedTasks = service.tasksByName();
		// Assert that the tasks are sorted by task name in ascending order, regardless of upper and lower case characters
		assertEquals("CLEAN", sortedTasks.get(0).getTaskName());
		assertEquals("InSpEcTiOn", sortedTasks.get(1).getTaskName());
		assertEquals("restock", sortedTasks.get(2).getTaskName());
	}
}