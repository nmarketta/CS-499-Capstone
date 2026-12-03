/*
 * Name: Nicholas Marketta
 * Date: May 27, 2025
 * Purpose: Unit test for testing the task service class
 */
package tests;
import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;

import org.junit.jupiter.api.Test;

import task.TaskService;

class TaskServiceTest {
	//clears Array List after each test to reset contact ID #
	@AfterEach
	void clearArray() throws Exception {
		TaskService.taskList.clear();
	}
	
	//Checks to see that tasks are being added correctly into the array list
	@Test
	void testAddTask() {
		
		String taskName = "Test";
		String description = "Testing Addition of task to list";
		
		TaskService service = new TaskService();
		assertTrue(TaskService.taskList.isEmpty());
		service.addTask(taskName, description);
		assertFalse(TaskService.taskList.isEmpty());
		assertEquals(0, TaskService.taskList.get(0).getTaskID());
		assertEquals(taskName, TaskService.taskList.get(0).getTaskName());
		assertEquals(description, TaskService.taskList.get(0).getDescription());
	}
	//Adds tasks to list and then tests to see if one can be successfully deleted
	@Test
	void testDeleteTask() {
		
		String taskName = "Test";
		String description = "Testing deletion of tasks from list";
		boolean test = false;
		
		TaskService service = new TaskService();
		assertTrue(TaskService.taskList.isEmpty());
		service.addTask(taskName, description);
		service.addTask(taskName, description);
		service.addTask(taskName, description);
		assertEquals(3, TaskService.taskList.size());
		service.deleteTask("1");
		assertEquals(2, TaskService.taskList.size());
		
		for (int i = 0; i < TaskService.taskList.size(); i++) {
			if (TaskService.taskList.get(i).getTaskID() == 1) {
				test = true;
			}
		}
		assertFalse(test);
	}
	/*
	 * The next 2 tests check to see that the functions to update task 
	 * name and description work properly
	 */
	@Test
	void testUpdateTaskName() {
		
		String taskName = "Test";
		String description = "Testing update function";
		
		TaskService service = new TaskService();
		service.addTask(taskName, description);
		assertEquals(taskName, TaskService.taskList.get(0).getTaskName());
		service.updateTaskName("0", "Updated Name");
		assertEquals("Updated Name", TaskService.taskList.get(0).getTaskName());
	}
	
	@Test
	void testUpdateDescription() {
		
		String taskName = "Test";
		String description = "Testing update function";
		
		TaskService service = new TaskService();
		service.addTask(taskName, description);
		assertEquals(description, TaskService.taskList.get(0).getDescription());
		service.updateDescription("0", "Updated Description");
		assertEquals("Updated Description", TaskService.taskList.get(0).getDescription());
	}

}
