package com.bank;

import java.util.Scanner;

public class BankApp {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		try {

		// --- Get UserAccount details from input ---
		System.out.println("--- Create New Account ---");
		System.out.print("Enter Account Number: ");
		String accountNumber = scanner.nextLine();

		System.out.print("Enter Account Holder Name: ");
		String accountHolderName = scanner.nextLine();
		System.out.print("Enter Initial Balance: ");
		double initialBalance = scanner.nextDouble();
		scanner.nextLine();
		UserAccount account = new UserAccount(accountNumber, accountHolderName, initialBalance);
		AccountService accountService = new AccountService();
		int choice;
		do {
			System.out.println("\n********** Banking System Application **********");
			System.out.println("1. Deposit");
			System.out.println("2. Withdraw");
			System.out.println("3. Check Balance");
			System.out.println("4. Account Information");
			System.out.println("5. View Transaction History");
			System.out.println("6. Exit");
			System.out.print("Enter your choice: ");
			choice = scanner.nextInt();

			switch (choice) {
			case 1:
				System.out.print("Enter deposit amount: ");
				double depositAmount = scanner.nextDouble();
				accountService.deposit(account, depositAmount); 
				break;
			case 2:
				System.out.print("Enter withdrawal amount: ");
				double withdrawAmount = scanner.nextDouble();
				accountService.withdraw(account, withdrawAmount); 
				break;
			case 3:
				accountService.checkBalance(account); 
				break;
			case 4:
				accountService.getAccountInfo(account); 
				break;
			case 5:
				accountService.printTransactionHistory(account); 
				break;
			case 6:
				System.out.println("Exiting the banking system. Goodbye!");
				break;
			default:
				System.out.println("Invalid choice. Please try again.");
			}
		} while (choice != 6);
		} catch (Exception e) {
			System.out.println(e);
		}

		scanner.close();
	}
}
