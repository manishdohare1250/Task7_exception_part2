package basic;

import java.util.Scanner;

public class _01_Student_admission_portal {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {

			System.out.print("Enter Name: ");
			String name = sc.nextLine();
			if (name.isEmpty()) {
				throw new NameIsEmptyException("Name can't be empty");
			}

			System.out.print("Enter Age: ");
			int age = sc.nextInt();
			if (age < 17 || age > 25) {
				throw new InvalidAgeException("Age should be between 17 and 25");
			}

			System.out.print("Enter Marks: ");
			double marks = sc.nextDouble();
			sc.nextLine();

			if (marks < 0 || marks > 100) {
				throw new InvalidMarksException("Marks should be between 0 and 100");
			}

			System.out.print("Enter Email: ");
			String email = sc.nextLine();
			if (!email.contains("@")) {
				throw new InvalidEmailException("Email must contain @");
			}

			System.out.print("Enter Phone Number: ");
			String phone = sc.nextLine();
			if (phone.length() != 10) {
				throw new InvalidPhoneException("Phone number should contain exactly 10 digits");
			}

			System.out.println("Admission Successful");

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		sc.close();
	}
}

class NameIsEmptyException extends RuntimeException {
	public NameIsEmptyException(String msg) {
		super(msg);
	}
}

class InvalidAgeException extends RuntimeException {
	public InvalidAgeException(String msg) {
		super(msg);
	}
}

class InvalidMarksException extends RuntimeException {
	public InvalidMarksException(String msg) {
		super(msg);
	}
}

class InvalidEmailException extends RuntimeException {
	public InvalidEmailException(String msg) {
		super(msg);
	}
}

class InvalidPhoneException extends RuntimeException {
	public InvalidPhoneException(String msg) {
		super(msg);
	}
}