package labcodeinspection;

import java.util.Locale;

/**
 * Represents an email account with user information, department assignment,
 * and automatic email generation with password creation.
 */
public class Email {

	/** The user's first name */
	private final String firstName;
	/** The user's last name */
	private final String lastName;
	/** The generated password for the email account */
	private String password;
	/** The department the user belongs to */
	private String department;
	/** The default length for generated passwords */
	private static final int PWD_LENGTH = 8;
	/** The generated email address */
	private String emailAddress;

	/**
	 * Constructs an Email object with the specified first and last names.
	 * @param firstName the user's first name
	 * @param lastName the user's last name
	 */
	public Email(final String firstName, final String lastName) {
		this.firstName = firstName;
		this.lastName = lastName;
	}

	/**
	 * Displays the user's information including name, department, email, and password.
	 */
	public void showInfo() {
		// Using System.out for console output as required by application
		// PMD SystemPrintln rule suppressed for necessary console interaction
		System.out.println("\nFIRST NAME= " + firstName + "\nLAST NAME= " + lastName); // NOPMD
		System.out.println("DEPARMENT= " + department + "\nEMAIL= " + emailAddress + "\nPASSWORD= " + password); // NOPMD
	}

	/**
	 * Sets the department based on the provided choice.
	 * @param depChoice the department choice (1=sales, 2=dev, 3=acct)
	 */
	public void setDeparment(final int depChoice) {
		switch (depChoice) {
		case 1:
			this.department = "sales";
			break;
		case 2:
			this.department = "dev";
			break;
		case 3:
			this.department = "acct";
			break;
		default:
			this.department = "unknown";
			break;
		}
	}

	/**
	 * Generates a random password of the specified length.
	 * @param length the desired password length
	 * @return a randomly generated password
	 */
	private String randomPassword(final int length) {
		final String set = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890#$&@*";
		final char[] password = new char[length];
		for (int i = 0; i < length; i++) {
			final int rand = (int) (Math.random() * set.length());
			password[i] = set.charAt(rand);
		}
		return new String(password);
	}

	/**
	 * Generates the email address and password for the user.
	 */
	public void generateEmail() {
		this.password = this.randomPassword(PWD_LENGTH);
		this.emailAddress = this.firstName.toLowerCase(Locale.ENGLISH) + this.lastName.toLowerCase(Locale.ENGLISH) + "@" + this.department
				+ ".espol.edu.ec";
	}
}
