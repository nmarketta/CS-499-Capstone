/*
 * Name: Nicholas Marketta
 * Date: May 27, 2025 
 * Purpose: Unit test for testing the task class
 */
package tests;

// UPDATE removed unused import statement
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import task.Task;

public class TaskTest {

	// Test to make sure that Task holds the necessary data
	@Test
	void testTask() {
		// Create a new Task object with valid data
		Task task = new Task("0", "Testing", "Testing that the Task class works properly");
		// Assert that the Task object holds the correct data
		assertEquals("0", task.getTaskID());
		assertEquals("Testing", task.getTaskName());
		assertEquals("Testing that the Task class works properly", task.getDescription());		
	}

	// Test to make sure task ID can not exceed max length 
	@Test
	void testTaskIdOverMaxLength() {
		// Throws IllegalArgumentException when trying to create a task with an ID that exceeds the max length of 10 characters
		assertThrows(IllegalArgumentException.class, () -> 
			new Task("12345678909", "Test", "Testing Task ID length")
		);
	}

	// UPDATE Added test to make sure Task ID can not be null
	@Test
	void testTaskIdNull() {
		// Throws IllegalArgumentException when trying to create a task with a null ID
		assertThrows(IllegalArgumentException.class, () -> 
			new Task(null, "Test", "Testing null task ID")
		);
	}

	// UPDATE Added test to make sure Task ID can not be blank
	@Test
	void testTaskIdBlank() {
		// Throws IllegalArgumentException when trying to create a task with a blank ID
		assertThrows(IllegalArgumentException.class, () -> 
			new Task(" ", "Test", "Testing blank task ID")
		);
	}

	// Test to make sure task name can not exceed max length
	@Test
	void testTaskNameOverMaxLength() {
		// Used String.repeat() to create a string that exceeds the max length of 20 characters
		String longName = "M".repeat(21);
		// Throws IllegalArgumentException when trying to create a task with a name that exceeds the max length of 20 characters
		assertThrows(IllegalArgumentException.class, () -> 
			new Task("0", longName, "Testing long task name")
		);
	}

	// Test to make sure name can not be null
	@Test
	void testTaskNameNull() {
		// Throws IllegalArgumentException when trying to create a task with a null name
		assertThrows(IllegalArgumentException.class, () -> 
			new Task("0", null, "Testing null task name")
		);
	}

	// Test to make sure name can not be blank
	@Test
	void testTaskNameBlank() {
		// Throws IllegalArgumentException when trying to create a task with a blank name
		assertThrows(IllegalArgumentException.class, () -> 
			new Task("0", " ", "Testing blank task name")
		);
	}

	// Test to make sure description can not exceed max length
	@Test
	void testDescriptionOverFiftyCharacters() {
		// Used String.repeat() to create a string that exceeds the max length of 50 characters
		String longDescription = "M".repeat(51);
		// Throws IllegalArgumentException when trying to create a task with a description that exceeds the max length of 50 characters
		assertThrows(IllegalArgumentException.class, () -> 
			new Task("0", "Test", longDescription)
		);
	}

	// Test to make sure description can not be null
	@Test
	void testDescriptionNull() {
		// Throws IllegalArgumentException when trying to create a task with a null description
		assertThrows(IllegalArgumentException.class, () -> 
			new Task("0", "Test", null)
		);
	}

	// Test to make sure description can not be blank
	@Test
	void testDescriptionBlank() {
		// Throws IllegalArgumentException when trying to create a task with a blank description
		assertThrows(IllegalArgumentException.class, () -> 
			new Task("0", "Test", " ")
		);
	}

	// UPDATE Added test to make sure max length works for all elements
	@Test 
	void testMaxLength() {
		// Used String.repeat() to create strings that are at the max length for each element
		String IdMaxString = "2".repeat(10);
		String nameMaxString = "N".repeat(20);
		String descriptionMaxString = "D".repeat(50);
		// Create a new Task object with the max length strings
		Task task = new Task(IdMaxString, nameMaxString, descriptionMaxString);
		// Assert that the Task object holds the correct data
		assertEquals("2".repeat(10), task.getTaskID());
		assertEquals("N".repeat(20), task.getTaskName());
		assertEquals("D".repeat(50), task.getDescription());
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
		String longName = "M".repeat(21);
		// Create a new Task object with valid data
		Task task = new Task(taskID, taskName, description);
		// Assert that exception is thrown when trying to set task name to a blank string
		assertThrows(IllegalArgumentException.class, ()-> 
				task.setTaskName(" ")
		);
		assertEquals("Test", task.getTaskName());
		// Assert that exception is thrown when trying to set task name to null
		assertThrows(IllegalArgumentException.class, ()-> 
				task.setTaskName(null)
		);
		assertEquals("Test", task.getTaskName());
		// Assert that exception is thrown when trying to set task name to string over max length
		assertThrows(IllegalArgumentException.class, ()-> 
			task.setTaskName(longName)
		);
		assertEquals("Test", task.getTaskName());
		// Assert that task name is set correctly when valid data is provided
		task.setTaskName("New Name");
		assertEquals("New Name", task.getTaskName());
	}
	
	@Test
	void testSetDescription() {
		String taskID = "0";
		String taskName = "Test";
		String description = "Testing";
		String longDescription = "M".repeat(51);
		
		Task task = new Task(taskID, taskName, description);
		// Assert that exception is thrown when trying to set description to a blank string
		assertThrows(IllegalArgumentException.class, ()-> 
				task.setDescription(" ")
		);
		assertEquals("Testing", task.getDescription());
		// Assert that exception is thrown when trying to set description to null
		assertThrows(IllegalArgumentException.class, ()-> 
				task.setDescription(null)
		);
		assertEquals("Testing", task.getDescription());
		// Assert that exception is thrown when trying to set description to string over max length
		assertThrows(IllegalArgumentException.class, ()-> 
			task.setDescription(longDescription)
		);
		assertEquals("Testing", task.getDescription());
		// Assert that description is set correctly when valid data is provided
		task.setDescription("New Description");
		assertEquals("New Description", task.getDescription());
	}
}
