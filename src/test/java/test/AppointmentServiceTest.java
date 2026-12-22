package test;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;
import org.junit.jupiter.api.Test;
import main.Appointment;
import main.AppointmentService;

public class AppointmentServiceTest {

	@Test
	public void testAddAppointment() {
		AppointmentService service = new AppointmentService();
		Date futureDate = new Date(System.currentTimeMillis() + 100000);
		Appointment appointment = new Appointment("1", futureDate, "Doctor visit");

		service.addAppointment(appointment);

		assertEquals(appointment, service.getAppointmentById("1"));
	}

	@Test
	public void testAddDuplicateAppointmentIdFails() {
		AppointmentService service = new AppointmentService();
		Date futureDate = new Date(System.currentTimeMillis() + 100000);

		Appointment appointment1 = new Appointment("1", futureDate, "Doctor visit");
		Appointment appointment2 = new Appointment("1", futureDate, "Dental cleaning");

		service.addAppointment(appointment1);

		assertThrows(IllegalArgumentException.class, () -> {
			service.addAppointment(appointment2);
		});
	}

	@Test
	public void testDeleteAppointment() {
		AppointmentService service = new AppointmentService();
		Date futureDate = new Date(System.currentTimeMillis() + 100000);
		Appointment appointment = new Appointment("1", futureDate, "Doctor visit");

		service.addAppointment(appointment);
		service.deleteAppointment("1");

		assertThrows(IllegalArgumentException.class, () -> {
			service.getAppointmentById("1");
		});
	}

	@Test
	public void testDeleteNonexistentAppointmentFails() {
		AppointmentService service = new AppointmentService();

		assertThrows(IllegalArgumentException.class, () -> {
			service.deleteAppointment("999");
		});
	}
}