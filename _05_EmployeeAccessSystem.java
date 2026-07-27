package basic;

import java.util.Scanner;

/*
 * 5. Employee Access System
 * 1. Add Employee
 * 2. View Employees
 * 3. Exit
 *
 * Only HR or Manager can add employees.
 * Otherwise AccessDeniedException is thrown.
 *
 * If array is full, EmployeeArrayFullException is thrown.
 *
 * Every add attempt should log a message in finally block.
 */

public class _05_EmployeeAccessSystem {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		String employees[] = new String[3];
		int count = 0;

		while (true) {

			System.out.println("\n===== Employee Access System =====");
			System.out.println("1. Add Employee");
			System.out.println("2. View Employees");
			System.out.println("3. Exit");
			System.out.print("Enter Choice: ");

			int choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {

			case 1:

				try {

					System.out.print("Enter Your Role (HR/Manager/Employee): ");
					String role = sc.nextLine();

					if (!(role.equalsIgnoreCase("HR") || role.equalsIgnoreCase("Manager"))) {
						throw new AccessDeniedException("Only HR or Manager can add employees.");
					}

					if (count == employees.length) {
						throw new EmployeeArrayFullException("Employee array is full.");
					}

					System.out.print("Enter Employee Name: ");
					employees[count] = sc.nextLine();
					count++;

					System.out.println("Employee Added Successfully.");

				} catch (Exception e) {

					System.out.println(e.getMessage());

				} finally {

					System.out.println("Access attempt logged.");

				}

				break;

			case 2:

				System.out.println("\nEmployee List");

				if (count == 0) {
					System.out.println("No Employees Found.");
				} else {

					for (int i = 0; i < count; i++) {
						System.out.println((i + 1) + ". " + employees[i]);
					}
				}

				break;

			case 3:

				System.out.println("Thank You!");
				sc.close();
				System.exit(0);

			default:
				System.out.println("Invalid Choice.");
			}

		}

	}
}

// Custom Exception

class AccessDeniedException extends RuntimeException {

	public AccessDeniedException(String msg) {
		super(msg);
	}
}

class EmployeeArrayFullException extends RuntimeException {

	public EmployeeArrayFullException(String msg) {
		super(msg);
	}
}