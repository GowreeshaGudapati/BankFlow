package com.bank;

import java.time.LocalDate;
import java.util.UUID;

public class AccountService {
	public void deposit(UserAccount account, double amount) {
		// Update balance via Account's setter
		if (amount > 0) {
			account.setBalance(account.getBalance() + amount);
			// Generate a unique transaction ID
			String transactionId = UUID.randomUUID().toString();
			// Create a new transaction with auto-generated date
			account.addTransaction(new Transaction(transactionId, "Deposit", amount, LocalDate.now()));
			System.out.println("Deposit successful. New balance: " + account.getBalance());
		} else {
			System.out.println("Invalid deposit amount.");
		}
	}

	public void withdraw(UserAccount account, double amount) {
		if (amount > 0 && amount <= account.getBalance()) {
			// Update balance via Account's setter
			account.setBalance(account.getBalance() - amount);
			// Generate a unique transaction ID
			String transactionId = UUID.randomUUID().toString();
			// Create a new transaction with auto-generated date
			account.addTransaction(new Transaction(transactionId, "Withdrawal", amount, LocalDate.now()));
			System.out.println("Withdrawal successful. New balance: " + account.getBalance());
		} else if (amount > account.getBalance()) {
			System.out.println("Insufficient balance.");
		} else {
			System.out.println("Invalid withdrawal amount.");
		}
	}

	public void checkBalance(UserAccount account) {
		System.out.println("Current balance: " + account.getBalance());
	}
	public void getAccountInfo(UserAccount account) {
        System.out.println("\tAccount Number: " + account.getAccountNumber());
        System.out.println("\tAccount Holder Name: " + account.getAccountHolderName());
        System.out.println("\tCurrent Balance: " + account.getBalance());
    }
	public void printTransactionHistory(UserAccount account) {
        System.out.println("\n--- Transaction History ---");
        for (Transaction transaction : account.getTransactions()) { 
            System.out.println(transaction);
        }
    }

}
