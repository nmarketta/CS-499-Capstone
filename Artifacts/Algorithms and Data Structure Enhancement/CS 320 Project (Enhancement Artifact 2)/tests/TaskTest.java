/*
 * Name: Nicholas Marketta
 * Date: May 27, 2025 (Updated: 11/17/2026)
 * Purpose: Unit test for testing the task class
 */
package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import task.Task;

public class TaskTest {

	//Test to make sure that Task holds the necessary data
	@Test
	void testTask() {
		Task task = new Task("0", "Testing", "Testing that the Task class works properly");
		assertEquals("0", task.getTaskID());
		assertEquals("Testing", task.getTaskName());
		assertEquals("Testing that the Task class works properly", task.getDescription());		
	}

	//Test to make sure task ID can not exceed max length 
	@Test
	void testTaskIdOverMaxLength() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Task("12345678909", "Test", "Testing Task ID length")
		);
	}

	//Test to make sure Task ID can not be null
	@Test
	void testTaskIdNull() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Task(null, "Test", "Testing null task ID")
		);
	}

	//Test to make sure Task ID can not be blank
	@Test
	void testTaskIdBlank() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Task(" ", "Test", "Testing blank task ID")
		);
	}

	//Test to make sure task name can not exceed max length
	@Test
	void testTaskNameOverMaxLength() {

		String longName = "M".repeat(21);

		assertThrows(IllegalArgumentException.class, () -> 
			new Task("0", longName, "Testing long task name")
		);
	}

	//Test to make sure name can not be null
	@Test
	void testTaskNameNull() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Task("0", null, "Testing null task name")
		);
	}

	//Test to make sure name can not be blank
	@Test
	void testTaskNameBlank() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Task("0", " ", "Testing blank task name")
		);
	}

	//Test to make sure description can not exceed max length
	@Test
	void testDescriptionOverFiftyCharacters() {

		String longDescription = "M".repeat(51);

		assertThrows(IllegalArgumentException.class, () -> 
			new Task("0", "Test", longDescription)
		);
	}

	//Test to make sure description can not be null
	@Test
	void testDescriptionNull() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Task("0", "Test", null)
		);
	}

	//Test to make sure description can not be blank
	@Test
	void testDescriptionBlank() {
		assertThrows(IllegalArgumentException.class, () -> 
			new Task("0", "Test", " ")
		);
	}

	//Test to make sure max length works for all elements
	@Test 
	void testMaxLength() {
		String IdMaxString = "2".repeat(10);
		String nameMaxString = "N".repeat(20);
		String descriptionMaxString = "D".repeat(50);

		Task task = new Task(IdMaxString, nameMaxString, descriptionMaxString);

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
		
		Task task = new Task(taskID, taskName, description);

		assertThrows(IllegalArgumentException.class, ()-> 
				task.setTaskName(" ")
		);
		assertEquals("Test", task.getTaskName());

		assertThrows(IllegalArgumentException.class, ()-> 
				task.setTaskName(null)
		);
		assertEquals("Test", task.getTaskName());

		assertThrows(IllegalArgumentException.class, ()-> 
			task.setTaskName(longName)
		);
		assertEquals("Test", task.getTaskName());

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

		assertThrows(IllegalArgumentException.class, ()-> 
				task.setDescription(" ")
		);
		assertEquals("Testing", task.getDescription());

		assertThrows(IllegalArgumentException.class, ()-> 
				task.setDescription(null)
		);
		assertEquals("Testing", task.getDescription());

		assertThrows(IllegalArgumentException.class, ()-> 
			task.setDescription(longDescription)
		);
		assertEquals("Testing", task.getDescription());

		task.setDescription("New Description");
		assertEquals("New Description", task.getDescription());
	}
}
