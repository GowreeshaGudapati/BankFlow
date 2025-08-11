package com.bank;

import java.time.LocalDate;

public class Transaction {

	private String transactionId;
	private String transactionType;
	private double amount;
	private LocalDate timestamp;

	public Transaction(String transactionId, String transactionType, double amount, LocalDate timestamp) {
		this.transactionId = transactionId;
		this.transactionType = transactionType;
		this.amount = amount;
		this.timestamp = timestamp;
	}

	@Override
	public String toString() {
		return "\tTransaction ID:\t " + transactionId + "\n\tTransaction Type: " + transactionType + "\n\tAmount\t:\t " + amount + "\n\tDate\t:\t "
				+ timestamp;
	}
}