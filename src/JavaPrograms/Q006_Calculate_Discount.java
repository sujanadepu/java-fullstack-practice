package JavaPrograms;

import java.util.Scanner;

/*WAP to accept item number, item name, rate and quantity. Find amount (rate * qty).
Calculate discount as follows
	if (amount >= 1000 and < 2000)
	   discount is 10% on amount
	if (amount >= 2000 and < 3000)
	   discount is 15% on amount
	if (amount >= 3000 and < 5000)
	   discount is 20% on amount
	if (amount >= 5000)
	   discount is 25% on amount

	Calculate net amount (amount - discount)

	Display item number, item name, amount, discount and net amount

	Program
	-------
	if (amount >= 1000 && amount < 2000)
	    discount = 0.10 * amount;*/

public class Q006_Calculate_Discount {

		public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        // Input item details
	        System.out.print("Enter item number: ");
	        int itemNumber = scanner.nextInt();
	        scanner.nextLine(); // Consume the newline

	        System.out.print("Enter item name: ");
	        String itemName = scanner.nextLine();

	        System.out.print("Enter rate: ");
	        double rate = scanner.nextDouble();

	        System.out.print("Enter quantity: ");
	        int quantity = scanner.nextInt();

	        // Calculate amount
	        double amount = rate * quantity;

	        // Calculate discount
	        double discount;
	        if (amount >= 1000 && amount < 2000) {
	            discount = 0.10 * amount;
	        } else if (amount >= 2000 && amount < 3000) {
	            discount = 0.15 * amount;
	        } else if (amount >= 3000 && amount < 5000) {
	            discount = 0.20 * amount;
	        } else if (amount >= 5000) {
	            discount = 0.25 * amount;
	        } else {
	            discount = 0.0;
	        }

	        // Calculate net amount
	        double netAmount = amount - discount;

	        // Display results
	        System.out.println("\nItem Details:");
	        System.out.println("Item Number: " + itemNumber);
	        System.out.println("Item Name: " + itemName);
	        System.out.println("Amount: $" + amount);
	        System.out.println("Discount: $" + discount);
	        System.out.println("Net Amount: $" + netAmount);
	    }
	


	}

