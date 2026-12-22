package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import main.Contact;
import main.ContactService;

public class ContactServiceTest {

	@Test
	public void testAddContact() {
		ContactService service = new ContactService();
		Contact contact = new Contact("1", "John", "Smith", "1234567890", "123 Main Street");

		service.addContact(contact);

		assertEquals(contact, service.getContactById("1"));
	}

	@Test
	public void testAddDuplicateContactIdFails() {
		ContactService service = new ContactService();
		Contact contact1 = new Contact("1", "John", "Smith", "1234567890", "123 Main Street");
		Contact contact2 = new Contact("1", "Jane", "Jones", "0987654321", "456 Oak Street");

		service.addContact(contact1);

		assertThrows(IllegalArgumentException.class, () -> {
			service.addContact(contact2);
		});
	}

	@Test
	public void testDeleteContact() {
		ContactService service = new ContactService();
		Contact contact = new Contact("1", "John", "Smith", "1234567890", "123 Main Street");

		service.addContact(contact);
		service.deleteContact("1");

		assertThrows(IllegalArgumentException.class, () -> {
			service.getContactById("1");
		});
	}

	@Test
	public void testDeleteNonexistentContactFails() {
		ContactService service = new ContactService();

		assertThrows(IllegalArgumentException.class, () -> {
			service.deleteContact("999");
		});
	}

	@Test
	public void testUpdateFirstName() {
		ContactService service = new ContactService();
		Contact contact = new Contact("1", "John", "Smith", "1234567890", "123 Main Street");

		service.addContact(contact);
		service.updateFirstName("1", "Jane");

		assertEquals("Jane", service.getContactById("1").getFirstName());
	}

	@Test
	public void testUpdateLastName() {
		ContactService service = new ContactService();
		Contact contact = new Contact("1", "John", "Smith", "1234567890", "123 Main Street");

		service.addContact(contact);
		service.updateLastName("1", "Jones");

		assertEquals("Jones", service.getContactById("1").getLastName());
	}

	@Test
	public void testUpdatePhone() {
		ContactService service = new ContactService();
		Contact contact = new Contact("1", "John", "Smith", "1234567890", "123 Main Street");

		service.addContact(contact);
		service.updatePhone("1", "0987654321");

		assertEquals("0987654321", service.getContactById("1").getPhone());
	}

	@Test
	public void testUpdateAddress() {
		ContactService service = new ContactService();
		Contact contact = new Contact("1", "John", "Smith", "1234567890", "123 Main Street");

		service.addContact(contact);
		service.updateAddress("1", "456 Oak Street");

		assertEquals("456 Oak Street", service.getContactById("1").getAddress());
	}

	@Test
	public void testUpdateNonexistentContactFails() {
		ContactService service = new ContactService();

		assertThrows(IllegalArgumentException.class, () -> {
			service.updateFirstName("999", "Jane");
		});
	}
}