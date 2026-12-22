package test;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;
import org.junit.jupiter.api.Test;
import main.Appointment;

public class AppointmentTest {

	@Test
	public void testValidAppointmentCreation() {
		Date futureDate = new Date(System.currentTimeMillis() + 100000);
		Appointment appointment = new Appointment("12345", futureDate, "Doctor visit");

		assertEquals("12345", appointment.getAppointmentId());
		assertEquals(futureDate, appointment.getAppointmentDate());
		assertEquals("Doctor visit", appointment.getDescription());
	}

	@Test
	public void testAppointmentIdCannotBeNull() {
		Date futureDate = new Date(System.currentTimeMillis() + 100000);

		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment(null, futureDate, "Doctor visit");
		});
	}

	@Test
	public void testAppointmentIdCannotBeTooLong() {
		Date futureDate = new Date(System.currentTimeMillis() + 100000);

		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("12345678901", futureDate, "Doctor visit");
		});
	}

	@Test
	public void testAppointmentDateCannotBeNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("12345", null, "Doctor visit");
		});
	}

	@Test
	public void testAppointmentDateCannotBeInPast() {
		Date pastDate = new Date(System.currentTimeMillis() - 100000);

		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("12345", pastDate, "Doctor visit");
		});
	}

	@Test
	public void testDescriptionCannotBeNull() {
		Date futureDate = new Date(System.currentTimeMillis() + 100000);

		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("12345", futureDate, null);
		});
	}

	@Test
	public void testDescriptionCannotBeTooLong() {
		Date futureDate = new Date(System.currentTimeMillis() + 100000);

		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("12345", futureDate,
					"This description is definitely longer than fifty characters total.");
		});
	}
}