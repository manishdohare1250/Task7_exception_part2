package basic;

import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * 6. ATM System
 * 1. Withdraw
 * 2. Deposit
 * 3. Check Balance
 * 4. Exit
 *
 * Throw:
 * - InsufficientBalanceException
 * - InvalidAmountException
 *
 * Deposit amount must be at least ₹100.
 * Stop the program after 3 invalid numeric inputs.
 */

public class _06_ATM_system {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		double balance = 5000;
		int invalidInputCount = 0;

		while (true) {

			System.out.println("\n===== ATM MENU =====");
			System.out.println("1. Withdraw");
			System.out.println("2. Deposit");
			System.out.println("3. Check Balance");
			System.out.println("4. Exit");
			System.out.print("Enter Choice: ");

			try {

				int choice = sc.nextInt();

				switch (choice) {

				case 1:

					System.out.print("Enter Withdrawal Amount: ");
					double withdraw = sc.nextDouble();

					if (withdraw <= 0) {
						throw new InvalidAmountException("Amount must be greater than zero.");
					}

					if (withdraw > balance) {
						throw new InsufficientBalanceException("Insufficient Balance.");
					}

					balance -= withdraw;
					System.out.println("Withdrawal Successful.");
					System.out.println("Available Balance: ₹" + balance);
					break;

				case 2:

					System.out.print("Enter Deposit Amount: ");
					double deposit = sc.nextDouble();

					if (deposit <= 0) {
						throw new InvalidAmountException("Amount must be greater than zero.");
					}

					if (deposit < 100) {
						throw new InvalidAmountException("Minimum deposit amount is ₹100.");
					}

					balance += deposit;
					System.out.println("Deposit Successful.");
					System.out.println("Available Balance: ₹" + balance);
					break;

				case 3:

					System.out.println("Current Balance: ₹" + balance);
					break;

				case 4:

					System.out.println("Thank You!");
					sc.close();
					System.exit(0);

				default:

					System.out.println("Invalid Choice.");
				}

			}

			catch (InvalidAmountException e) {
				System.out.println(e.getMessage());
			}

			catch (InsufficientBalanceException e) {
				System.out.println(e.getMessage());
			}

			catch (InputMismatchException e) {

				invalidInputCount++;

				System.out.println("Invalid Numeric Input.");

				sc.nextLine();

				if (invalidInputCount == 3) {
					System.out.println("Program terminated after 3 invalid numeric inputs.");
					break;
				}
			}

			catch (Exception e) {
				System.out.println(e.getMessage());
			}

			finally {
				System.out.println("Transaction Logged.");
			}
		}

		sc.close();
	}
}

// Custom Exceptions

class InsufficientBalanceException extends RuntimeException {

	public InsufficientBalanceException(String msg) {
		super(msg);
	}
}

class InvalidAmountException extends RuntimeException {

	public InvalidAmountException(String msg) {
		super(msg);
	}
}