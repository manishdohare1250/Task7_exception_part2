package basic;

import java.util.Scanner;

/*
 * 3. Bank Account Opening System
 * Accept:
 * Customer Name
 * Aadhaar Number
 * PAN Number
 * Initial Deposit
 * Mobile Number
 *
 * Validate:
 * Aadhaar must contain exactly 12 digits.
 * PAN should follow the standard format.
 * Initial deposit must be at least ₹1000.
 * Mobile number must be valid.
 */

public class _03_Bank_Account_Openning_system {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {

			System.out.print("Enter Customer Name: ");
			String name = sc.nextLine();

			System.out.print("Enter Aadhaar Number: ");
			String aadhaar = sc.nextLine();

			if (!aadhaar.matches("\\d{12}")) {
				throw new InvalidAadhaarException("Aadhaar number must contain exactly 12 digits.");
			}

			System.out.print("Enter PAN Number: ");
			String pan = sc.nextLine();

			if (!pan.matches("[A-Z]{5}[0-9]{4}[A-Z]")) {
				throw new InvalidPANException("Invalid PAN Number.");
			}

			System.out.print("Enter Initial Deposit: ");
			double deposit = sc.nextDouble();
			sc.nextLine();

			if (deposit < 1000) {
				throw new InvalidDepositException("Initial deposit must be at least ₹1000.");
			}

			System.out.print("Enter Mobile Number: ");
			String mobile = sc.nextLine();

			if (!mobile.matches("\\d{10}")) {
				throw new InvalidMobileException2("Mobile number must contain exactly 10 digits.");
			}

			System.out.println("\nBank Account Opened Successfully.");

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		sc.close();
	}
}

// Custom Exceptions

class InvalidAadhaarException extends RuntimeException {
	public InvalidAadhaarException(String msg) {
		super(msg);
	}
}

class InvalidPANException extends RuntimeException {
	public InvalidPANException(String msg) {
		super(msg);
	}
}

class InvalidDepositException extends RuntimeException {
	public InvalidDepositException(String msg) {
		super(msg);
	}
}

class InvalidMobileException2 extends RuntimeException {
	public InvalidMobileException2(String msg) {
		super(msg);
	}
}