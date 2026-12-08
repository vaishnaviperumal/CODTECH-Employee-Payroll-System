package payroll;

import java.util.ArrayList;
import java.util.Scanner;

public class PayrollSystem {

	public static void main(String[] args) {
		// List to store employee payroll records
		ArrayList<String> payroll = new ArrayList<>();
		Scanner sc = new Scanner(System.in);

		// Display menu options
		System.out.println("1. Add Payroll");
		System.out.println("2. View Payroll");
		System.out.println("3. Update First Payroll");
		System.out.println("4. Delete First Payroll");
		System.out.print("Enter your choice (1-4): ");

		int choice = sc.nextInt();
		sc.nextLine(); // Clear extra Enter key

		switch (choice) {
			case 1:
				// Get employee details and salary values
				System.out.print("Enter ID and Name (101-Ravi): ");
				String emp = sc.nextLine();

				System.out.print("Enter Base Salary: ");
				double base = sc.nextDouble();

				System.out.print("Enter Bonus: ");
				double bonus = sc.nextDouble();

				System.out.print("Enter Deduction: ");
				double deduction = sc.nextDouble();

				// Calculate net salary and save record
				double netSalary = base + bonus - deduction;
				String record = emp + " | Base: " + base + " | Net: " + netSalary;

				payroll.add(record);
				System.out.println("Added! Current list: " + payroll);
				break;

			case 2:
				// View all stored payroll records
				System.out.println("Payroll list: " + payroll);
				break;

			case 3:
				// Update the first payroll record with new salary details
				System.out.print("Enter new ID and Name (101-Ravi): ");
				String newEmp = sc.nextLine();

				System.out.print("Enter new Base Salary: ");
				double newBase = sc.nextDouble();

				System.out.print("Enter new Bonus: ");
				double newBonus = sc.nextDouble();

				System.out.print("Enter new Deduction: ");
				double newDeduction = sc.nextDouble();

				double newNet = newBase + newBonus - newDeduction;
				payroll.set(0, newEmp + " | Base: " + newBase + " | Net: " + newNet);
				System.out.println("Updated! Current list: " + payroll);
				break;

			case 4:
				// Delete the first payroll record
				payroll.remove(0);
				System.out.println("Deleted! Current list: " + payroll);
				break;

			default:
				System.out.println("Invalid choice");
		}

		sc.close();
	}
}
