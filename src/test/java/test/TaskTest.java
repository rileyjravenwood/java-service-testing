package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import main.Task;

public class TaskTest {

	@Test
	public void testValidTaskCreation() {
		Task task = new Task("12345", "Homework", "Finish Java project");
		assertEquals("12345", task.getTaskId());
		assertEquals("Homework", task.getName());
		assertEquals("Finish Java project", task.getDescription());
	}

	@Test
	public void testTaskIdCannotBeNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Task(null, "Homework", "Finish Java project");
		});
	}

	@Test
	public void testTaskIdCannotBeTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Task("12345678901", "Homework", "Finish Java project");
		});
	}

	@Test
	public void testNameCannotBeNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Task("12345", null, "Finish Java project");
		});
	}

	@Test
	public void testNameCannotBeTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Task("12345", "ThisNameIsWayTooLong123", "Finish Java project");
		});
	}

	@Test
	public void testDescriptionCannotBeNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Task("12345", "Homework", null);
		});
	}

	@Test
	public void testDescriptionCannotBeTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Task("12345", "Homework",
					"This description is definitely longer than fifty characters total.");
		});
	}

	@Test
	public void testUpdateName() {
		Task task = new Task("12345", "Homework", "Finish Java project");
		task.setName("Reading");
		assertEquals("Reading", task.getName());
	}

	@Test
	public void testUpdateDescription() {
		Task task = new Task("12345", "Homework", "Finish Java project");
		task.setDescription("Read chapter 4");
		assertEquals("Read chapter 4", task.getDescription());
	}
}