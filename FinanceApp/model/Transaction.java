package model;

import java.time.LocalDateTime;

public class Transaction {
	public int id;
	public int accountId;
	public String txnType;
	public double amount;
	public LocalDateTime createdAt;
	
	public Transaction(int id, int accountId, String txnType, double amount, LocalDateTime createdAt) {
		this.id = id;
		this.accountId = accountId;
		this.txnType = txnType;
		this.amount = amount;
		this.createdAt = createdAt;
	}
	
	public int getId() { return id; }
	public int getAccountId() { return accountId; }
	public String getTxnType() { return txnType; }
	public double getAmount() { return amount; }
	public LocalDateTime getCreatedAt() { return createdAt; }
	
}