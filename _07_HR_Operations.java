package basic;

import java.util.Scanner;

/*
 * HR or Manager can:
 * 1. Add Employee
 * 2. Update Salary
 * 3. Promote Employee
 *
 * Unauthorized role -> AccessDeniedException
 * Salary below minimum wage -> InvalidSalaryException
 */

public class _07_HR_Operations {

	static String employeeName = "";
	static double salary = 20000;

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {

			System.out.print("Enter Your Role (HR/Manager/Employee): ");
			String role = sc.nextLine();

			System.out.println("\n1. Add Employee");
			System.out.println("2. Update Salary");
			System.out.println("3. Promote Employee");

			System.out.print("Enter Choice: ");
			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {

			case 1:
				System.out.print("Enter Employee Name: ");
				String name = sc.nextLine();
				addEmployee(role, name);
				break;

			case 2:
				System.out.print("Enter New Salary: ");
				double newSalary = sc.nextDouble();
				updateSalary(role, newSalary);
				break;

			case 3:
				promoteEmployee(role);
				break;

			default:
				System.out.println("Invalid Choice");
			}

		} catch (AccessDeniedException1 | InvalidSalaryException1 e) {
			System.out.println(e.getMessage());
		}

		sc.close();
	}

	// Add Employee
	static void addEmployee(String role, String name) {

		if (!(role.equalsIgnoreCase("HR") || role.equalsIgnoreCase("Manager"))) {
			throw new AccessDeniedException("Access Denied! Only HR or Manager can add employees.");
		}

		employeeName = name;
		System.out.println("Employee Added Successfully.");
	}

	// Update Salary
	static void updateSalary(String role, double newSalary) {

		if (!(role.equalsIgnoreCase("HR") || role.equalsIgnoreCase("Manager"))) {
			throw new AccessDeniedException("Access Denied! Only HR or Manager can update salary.");
		}

		if (newSalary < 15000) {
			throw new InvalidSalaryException("Salary cannot be below ₹15000.");
		}

		salary = newSalary;

		System.out.println("Salary Updated Successfully.");
	}

	// Promote Employee
	static void promoteEmployee(String role) {

		if (!(role.equalsIgnoreCase("HR") || role.equalsIgnoreCase("Manager"))) {
			throw new AccessDeniedException("Access Denied! Only HR or Manager can promote employees.");
		}

		System.out.println(employeeName + " has been promoted successfully.");
	}
}

// Custom Exception
class AccessDeniedException1 extends RuntimeException {

	public AccessDeniedException1(String msg) {
		super(msg);
	}
}

class InvalidSalaryException1 extends RuntimeException {

	public InvalidSalaryException1(String msg) {
		super(msg);
	}
}