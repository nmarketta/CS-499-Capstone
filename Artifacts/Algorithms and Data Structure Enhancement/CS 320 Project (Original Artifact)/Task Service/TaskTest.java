/*
 * Name: Nicholas Marketta
 * Date: May 27, 2025
 * Purpose: Unit test for testing the task class
 */
package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import task.Task;

public class TaskTest {

	@Test
	void testTask() {
		Task task = new Task("0", "Testing", "Testing that the Task class works properly");
		assertTrue(task.getTaskID() == 0);
		assertTrue(task.getTaskName().equals("Testing"));
		assertTrue(task.getDescription().equals("Testing that the Task class works properly"));		
	}
	//Test to make sure task ID can not exceed 10 characters
	@Test
	void testTaskIdOverTenCharacters() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Task("55555555566", "Test", "Testing Task ID length");
		});
	}
	/*
	 * The next 2 tests ensure that the fields are not left null
	 */
	@Test
	void testTaskNameNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Task("0", null, "Testing null task name");
		});
	}
	@Test
	void testDescriptionNull() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Task("0", "Test", null);
		});
	}
	/*
	 * The next 2 tests ensure the maximum character lengths
	 * are never exceeded for each field
	 */
	@Test
	void testTaskNameOverTwentyCharacters() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Task("0", "Test name that is far far too long", "Testing long task name");
		});
	}
	@Test
	void testDescriptionOverFiftyCharacters() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
			new Task("0", "Test", "Testing for when the description is "
					+ "way way way way way way way way way way way way way "
					+ "way way waaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaay too looooooooooooooooooong");
		});
	}
	/*
	 * The next 2 tests check to see that the mutators only set
	 * when requirements are fulfilled and throw an error if not
	 */
	@Test
	void testSetTaskName() {
		String taskID = "0";
		String taskName = "Test";
		String description = "Testing";
		
		Task task = new Task(taskID, taskName, description);
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
				task.setTaskName("");
		});
		assertEquals("Test", task.getTaskName());
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
			task.setTaskName("This name is over twenty characters and is way too long to be a task name as the requirements for this field is twenty characters or under, therefore, this set will fail.");
		});
		assertEquals("Test", task.getTaskName());
		task.setTaskName("New Name");
		assertEquals("New Name", task.getTaskName());
	}
	
	@Test
	void testSetDescription() {
		String taskID = "0";
		String taskName = "Test";
		String description = "Testing";
		
		Task task = new Task(taskID, taskName, description);
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
				task.setDescription("");
		});
		assertEquals("Testing", task.getDescription());
		Assertions.assertThrows(IllegalArgumentException.class, ()-> {
			task.setDescription("This description is over fifty characters and is way too long to be a description as the requirements for this field is fifty characters or under, therefore, this set will fail.");
		});
		assertEquals("Testing", task.getDescription());
		task.setDescription("New Description");
		assertEquals("New Description", task.getDescription());
	}

}
