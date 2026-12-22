package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import main.Task;
import main.TaskService;

public class TaskServiceTest {

	@Test
	public void testAddTask() {
		TaskService service = new TaskService();
		Task task = new Task("1", "Homework", "Finish Java project");

		service.addTask(task);

		assertEquals(task, service.getTaskById("1"));
	}

	@Test
	public void testAddDuplicateTaskIdFails() {
		TaskService service = new TaskService();
		Task task1 = new Task("1", "Homework", "Finish Java project");
		Task task2 = new Task("1", "Reading", "Read chapter 4");

		service.addTask(task1);

		assertThrows(IllegalArgumentException.class, () -> {
			service.addTask(task2);
		});
	}

	@Test
	public void testDeleteTask() {
		TaskService service = new TaskService();
		Task task = new Task("1", "Homework", "Finish Java project");

		service.addTask(task);
		service.deleteTask("1");

		assertThrows(IllegalArgumentException.class, () -> {
			service.getTaskById("1");
		});
	}

	@Test
	public void testDeleteNonexistentTaskFails() {
		TaskService service = new TaskService();

		assertThrows(IllegalArgumentException.class, () -> {
			service.deleteTask("999");
		});
	}

	@Test
	public void testUpdateName() {
		TaskService service = new TaskService();
		Task task = new Task("1", "Homework", "Finish Java project");

		service.addTask(task);
		service.updateName("1", "Reading");

		assertEquals("Writing", service.getTaskById("1").getName());
	}

	@Test
	public void testUpdateDescription() {
		TaskService service = new TaskService();
		Task task = new Task("1", "Homework", "Finish Java project");

		service.addTask(task);
		service.updateDescription("1", "Read chapter 4");

		assertEquals("Read chapter 4", service.getTaskById("1").getDescription());
	}

	@Test
	public void testUpdateNonexistentTaskFails() {
		TaskService service = new TaskService();

		assertThrows(IllegalArgumentException.class, () -> {
			service.updateName("999", "Reading");
		});
	}
}
