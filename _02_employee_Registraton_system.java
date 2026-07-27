package basic;

import java.util.Scanner;

//2. Employee Registration System,Develop an employee registration portal that accepts Employee ID,
//Name, Age, Email, Mobile Number, Department, and Salary.
//Validate:
//● Employee ID must start with EMP.
//● Age must be between 21 and 60.
//● Email must belong to company.com.
//● Salary should be greater than ₹15,000.
//● Mobile number must contain exactly 10 digits.
//Throw custom exceptions for invalid data.


public class _02_employee_Registraton_system {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {

			System.out.print("Enter Employee ID: ");
			String empId = sc.nextLine();

			if (!empId.startsWith("EMP")) {
				throw new InvalidEmployeeIdException("Employee ID must start with EMP.");
			}

			System.out.print("Enter Name: ");
			String name = sc.nextLine();

			System.out.print("Enter Age: ");
			int age = sc.nextInt();
			sc.nextLine();

			if (age < 21 || age > 60) {
				throw new InvalidAgeException2("Age must be between 21 and 60.");
			}

			System.out.print("Enter Email: ");
			String email = sc.nextLine();

			if (!email.endsWith("@company.com")) {
				throw new InvalidEmailException2("Email must belong to company.com.");
			}

			System.out.print("Enter Mobile Number: ");
			String mobile = sc.nextLine();

			if (!mobile.matches("\\d{10}")) {
				throw new InvalidMobileException("Mobile number must contain exactly 10 digits.");
			}

			System.out.print("Enter Department: ");
			String department = sc.nextLine();

			System.out.print("Enter Salary: ");
			double salary = sc.nextDouble();

			if (salary <= 15000) {
				throw new InvalidSalaryException("Salary should be greater than ₹15,000.");
			}

			System.out.println("\nEmployee Registered Successfully!");

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		sc.close();
	}
}

// Custom Exceptions

class InvalidEmployeeIdException extends RuntimeException {
	public InvalidEmployeeIdException(String msg) {
		super(msg);
	}
}

class InvalidAgeException2 extends RuntimeException {
	public InvalidAgeException2(String msg) {
		super(msg);
	}
}

class InvalidEmailException2 extends RuntimeException {
	public InvalidEmailException2(String msg) {
		super(msg);
	}
}

class InvalidMobileException extends RuntimeException {
	public InvalidMobileException(String msg) {
		super(msg);
	}
}

class InvalidSalaryException extends RuntimeException {
	public InvalidSalaryException(String msg) {
		super(msg);
	}
}