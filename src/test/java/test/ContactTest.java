package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import main.Contact;

public class ContactTest {

	@Test
	public void testValidContactCreation() {
		Contact contact = new Contact("12345", "John", "Smith", "1234567890", "123 Main Street");
		assertEquals("12345", contact.getContactId());
		assertEquals("John", contact.getFirstName());
		assertEquals("Smith", contact.getLastName());
		assertEquals("1234567890", contact.getPhone());
		assertEquals("123 Main Street", contact.getAddress());
	}

	@Test
	public void testContactIdCannotBeNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(null, "John", "Smith", "1234567890", "123 Main Street");
		});
	}

	@Test
	public void testContactIdCannotBeTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345678901", "John", "Smith", "1234567890", "123 Main Street");
		});
	}

	@Test
	public void testFirstNameCannotBeNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", null, "Smith", "1234567890", "123 Main Street");
		});
	}

	@Test
	public void testFirstNameCannotBeTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "Christopher", "Smith", "1234567890", "123 Main Street");
		});
	}

	@Test
	public void testLastNameCannotBeNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "John", null, "1234567890", "123 Main Street");
		});
	}

	@Test
	public void testLastNameCannotBeTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "John", "Christopher", "1234567890", "123 Main Street");
		});
	}

	@Test
	public void testPhoneMustBeExactly10Digits() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "John", "Smith", "12345", "123 Main Street");
		});
	}

	@Test
	public void testPhoneCannotContainLetters() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "John", "Smith", "12345abcde", "123 Main Street");
		});
	}

	@Test
	public void testAddressCannotBeNull() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "John", "Smith", "1234567890", null);
		});
	}

	@Test
	public void testAddressCannotBeTooLong() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "John", "Smith", "1234567890", "1234567890123456789012345678901");
		});
	}

	@Test
	public void testUpdateFirstName() {
		Contact contact = new Contact("12345", "John", "Smith", "1234567890", "123 Main Street");
		contact.setFirstName("Jane");
		assertEquals("Jane", contact.getFirstName());
	}

	@Test
	public void testUpdateLastName() {
		Contact contact = new Contact("12345", "John", "Smith", "1234567890", "123 Main Street");
		contact.setLastName("Jones");
		assertEquals("Jones", contact.getLastName());
	}

	@Test
	public void testUpdatePhone() {
		Contact contact = new Contact("12345", "John", "Smith", "1234567890", "123 Main Street");
		contact.setPhone("0987654321");
		assertEquals("0987654321", contact.getPhone());
	}

	@Test
	public void testUpdateAddress() {
		Contact contact = new Contact("12345", "John", "Smith", "1234567890", "123 Main Street");
		contact.setAddress("456 Oak Street");
		assertEquals("456 Oak Street", contact.getAddress());
	}
}