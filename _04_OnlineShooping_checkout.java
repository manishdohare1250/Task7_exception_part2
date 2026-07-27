package basic;

import java.util.Scanner;

/*
 * 4. Online Shopping Checkout
 * Accept:
 * Product Name
 * Quantity
 * Price
 * Delivery Address
 * Mobile Number
 *
 * Validate:
 * Quantity > 0
 * Price > 0
 * Address should not be empty
 * Mobile number should be valid
 * Calculate the total bill if all validations pass.
 */

public class _04_OnlineShooping_checkout {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {

			System.out.print("Enter Product Name: ");
			String product = sc.nextLine();

			System.out.print("Enter Quantity: ");
			int quantity = sc.nextInt();

			if (quantity <= 0) {
				throw new InvalidQuantityException("Quantity must be greater than 0.");
			}

			System.out.print("Enter Price: ");
			double price = sc.nextDouble();
			sc.nextLine();

			if (price <= 0) {
				throw new InvalidPriceException("Price must be greater than 0.");
			}

			System.out.print("Enter Delivery Address: ");
			String address = sc.nextLine();

			if (address.isEmpty()) {
				throw new InvalidAddressException("Address cannot be empty.");
			}

			System.out.print("Enter Mobile Number: ");
			String mobile = sc.nextLine();

			if (!mobile.matches("\\d{10}")) {
				throw new InvalidMobileException3("Mobile number must contain exactly 10 digits.");
			}

			double totalBill = quantity * price;

			System.out.println("\nOrder Placed Successfully!");
			System.out.println("Product Name : " + product);
			System.out.println("Quantity     : " + quantity);
			System.out.println("Price        : ₹" + price);
			System.out.println("Total Bill   : ₹" + totalBill);

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		sc.close();
	}
}

// Custom Exceptions

class InvalidQuantityException extends RuntimeException {
	public InvalidQuantityException(String msg) {
		super(msg);
	}
}

class InvalidPriceException extends RuntimeException {
	public InvalidPriceException(String msg) {
		super(msg);
	}
}

class InvalidAddressException extends RuntimeException {
	public InvalidAddressException(String msg) {
		super(msg);
	}
}

class InvalidMobileException3 extends RuntimeException {
	public InvalidMobileException3(String msg) {
		super(msg);
	}
}