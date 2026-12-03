/*
 * Name: Nicholas Marketta
 * Date: May 27, 2025 (Updated: 11/17/2026)
 * Purpose: Unit test for testing the task service class
 */
package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import task.Task;
import task.TaskService;

class TaskServiceTest {

	//For testing purposes, this method will create a task
	private String testTask(TaskService service) {
		return service.addTask("Test", "Test description");
	}
	
	//Checks to see that tasks are being added correctly into the array list
	@Test
	void testAddTask() {
		
		TaskService service = new TaskService();
		assertEquals(0, service.getTaskCount());

		String taskID = service.addTask("Test", "Testing addition of task to list");
		assertEquals("0", taskID);
		assertEquals(1, service.getTaskCount());
		assertTrue(service.taskExists("0"));

		Task task = service.getTask("0");
		assertEquals("0", task.getTaskID());
		assertEquals("Test", task.getTaskName());
		assertEquals("Testing addition of task to list", task.getDescription());
	}

	//Test to make sure that unique IDs are generated for each task added
	@Test
	void testUniqueTaskIDs() {

		TaskService service = new TaskService();

		String taskID1 = testTask(service);
		String taskID2 = service.addTask("Test2", "Second Task");
		String taskID3 = service.addTask("Task3", "Third Task");

		assertEquals("0", taskID1);
		assertEquals("1", taskID2);
		assertEquals("2", taskID3);
		assertEquals(3, service.getTaskCount());
	}

	//Test to make sure that deleting task works correctly
	@Test
	void testDeleteTask() {

		TaskService service = new TaskService();
		testTask(service);
		assertEquals(1, service.getTaskCount());
		
		testTask(service);
		testTask(service);
		assertEquals(3, service.getTaskCount());

		service.deleteTask("1");
		assertEquals(2, service.getTaskCount());
		assertFalse(service.taskExists("1"));
	}

	//Test to make sure that deleting a task that does not exist trows an exception
	@Test void testDeleteNonExistentTask() {

		TaskService service = new TaskService();

		testTask(service);
		testTask(service);
		testTask(service);
		assertEquals(3, service.getTaskCount());

		assertThrows(IllegalArgumentException.class, () ->
			service.deleteTask("5")
		);
	}

	//Test to make sure that deleting a task ID that is null throws an exception
	@Test
	void testDeleteNullTaskID() {

		TaskService service = new TaskService();

		assertThrows(IllegalArgumentException.class, () -> 
			service.deleteTask(null)
		);
	}

	//Test to make sure that deleting a task ID that is null throws an exception
	@Test
	void testDeleteBlankTaskID() {

		TaskService service = new TaskService();

		assertThrows(IllegalArgumentException.class, () -> 
			service.deleteTask(" ")
		);
	}

	//Test to make sure that a task can be found correctly
	@Test
	void testGetTask() {

		TaskService service = new TaskService();

		testTask(service);
		assertEquals(1, service.getTaskCount());

		Task task = service.getTask("0");
		assertEquals("0", task.getTaskID());
		assertEquals("Test", task.getTaskName());
		assertEquals("Test description", task.getDescription());
	}

	//Test to make sure that getting a task that does not exist throws an exception
	@Test void testGetNonExistentTask() {

		TaskService service = new TaskService();

		testTask(service);
		testTask(service);
		testTask(service);
		assertEquals(3, service.getTaskCount());

		assertThrows(IllegalArgumentException.class, () ->
			service.getTask("5")
		);
	}

	//Test to make sure that getting a task ID that is null throws an exception
	@Test
	void testGetNullTaskID() {

		TaskService service = new TaskService();

		assertThrows(IllegalArgumentException.class, () -> 
			service.getTask(null)
		);
	}

	//Test to make sure that getting a task ID that is blank throws an exception
	@Test
	void testGetBlankTaskID() {

		TaskService service = new TaskService();

		assertThrows(IllegalArgumentException.class, () -> 
			service.getTask(" ")
		);
	}

	//Test to make sure task exists function works properly
	@Test
	void testTaskExists() {
		
		TaskService service = new TaskService();

		testTask(service);
		assertTrue(service.taskExists("0"));
		assertFalse(service.taskExists("1"));
	}

	//Test to make sure that null task ID throws exception when checking if task exists
	@Test
	void testTaskExistsNullTaskID() {

		TaskService service = new TaskService();

		assertThrows(IllegalArgumentException.class, () -> 
			service.taskExists(null)
		);
	}

	//Test to make sure that blank task ID throws exception when checking if task exists
	@Test
	void testTaskExistsBlankTaskID() {

		TaskService service = new TaskService();

		assertThrows(IllegalArgumentException.class, () -> 
			service.taskExists(" ")
		);
	}

	//Test to make sure updating task name works properly
	@Test
	void testUpdateTaskName() {
	
		TaskService service = new TaskService();
		testTask(service);

		assertEquals("Test", service.getTask("0").getTaskName());
		service.updateTaskName("0", "Updated Name");
		assertEquals("Updated Name", service.getTask("0").getTaskName());
	}

	//Test to make sure invalid task name updates throw exception
	@Test 
	void testUpdateInvalidTaskName() {

		TaskService service = new TaskService();
		testTask(service);
		String longName = "M".repeat(21);

		assertThrows(IllegalArgumentException.class, () -> 
			service.updateTaskName("0", " ")
		);

		assertThrows(IllegalArgumentException.class, () -> 
			service.updateTaskName("0", null)
		);

		assertThrows(IllegalArgumentException.class, () ->
			service.updateTaskName("0", longName)
		);

		assertEquals("Test", service.getTask("0").getTaskName());
	}
	
	//Test to make sure updating description works properly
	@Test
	void testUpdateDescription() {
		
		TaskService service = new TaskService();
		testTask(service);

		assertEquals("Test description", service.getTask("0").getDescription());
		service.updateDescription("0", "Updated Description");
		assertEquals("Updated Description", service.getTask("0").getDescription());
	}

	//Test to make sure invalid task description updates throw exception
	@Test 
	void testUpdateInvalidTaskDescription() {

		TaskService service = new TaskService();
		testTask(service);
		String longDescription = "M".repeat(51);

		assertThrows(IllegalArgumentException.class, () -> 
			service.updateDescription("0", " ")
		);

		assertThrows(IllegalArgumentException.class, () -> 
			service.updateDescription("0", null)
		);

		assertThrows(IllegalArgumentException.class, () ->
			service.updateDescription("0", longDescription)
		);

		assertEquals("Test description", service.getTask("0").getDescription());
	}

	//Test to make sure updating a task that doesn't exist throws an exception
	@Test
	void testUpdateNonExistentTask() {

		TaskService service = new TaskService();

		assertThrows(IllegalArgumentException.class, () ->
			service.updateTaskName("3", "New Task")
		);

		assertThrows(IllegalArgumentException.class, () ->
			service.updateDescription("3", "New Description")
		);
	}

	//Test to make sure contact count function updates correctly
	@Test 
	void testGetTaskCount() {

		TaskService service = new TaskService();

		assertEquals(0, service.getTaskCount());

		testTask(service);
		assertEquals(1, service.getTaskCount());

		testTask(service);
		assertEquals(2, service.getTaskCount());

		service.deleteTask("0");
		assertEquals(1, service.getTaskCount());
	}

	//Test to make sure deleting a task does not reuse its ID for new task
	@Test void testTaskIdNotReused() {

		TaskService service = new TaskService();

		service.addTask("Test", "Test description");
		service.deleteTask("0");

		String newTask = service.addTask("New test", "New description");

		assertEquals("1", newTask);
		assertTrue(service.taskExists("1"));
		assertFalse(service.taskExists("0"));
	}

	//UPDATE Test to make sure that tasks are sorted alphabetically by task name
	@Test void testTasksByName() {

		TaskService service = new TaskService();

		service.addTask("Restock", "Last Task");
		service.addTask("Clean", "First Task");
		service.addTask("Inspection", "Middle Task");

		List<Task> sortedTasks = service.tasksByName();
		assertEquals(3, sortedTasks.size());

		assertEquals("Clean", sortedTasks.get(0).getTaskName());
		assertEquals("Inspection", sortedTasks.get(1).getTaskName());
		assertEquals("Restock", sortedTasks.get(2).getTaskName());
	}

	//UPDATE Test to make sure that sorting is case-insensitive for tasks
	@Test void testSortTasksCaseInsensitive() {

		TaskService service = new TaskService();

		service.addTask("restock", "Last Task");
		service.addTask("CLEAN", "First Task");
		service.addTask("InSpEcTiOn", "Middle Task");

		List<Task> sortedTasks = service.tasksByName();

		assertEquals("CLEAN", sortedTasks.get(0).getTaskName());
		assertEquals("InSpEcTiOn", sortedTasks.get(1).getTaskName());
		assertEquals("restock", sortedTasks.get(2).getTaskName());
	}
}