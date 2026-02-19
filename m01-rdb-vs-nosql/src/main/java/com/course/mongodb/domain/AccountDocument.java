package com.course.mongodb.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "accounts")
public class AccountDocument {

    @Id
    private String id;

    @Field("accountNumber")
    private String accountNumber;

    @Field("balance")
    private BigDecimal balance;

    @Field("status")
    private String status;

    @Field("createdAt")
    private LocalDateTime createdAt;

    @Field("transactions")
    private List<TransactionDocument> transactions = new ArrayList<>();

    public AccountDocument() {
    }

    public AccountDocument(String accountNumber, BigDecimal balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.status = "ACTIVE";
        this.createdAt = LocalDateTime.now();
    }

    public void deposit(BigDecimal amount) {
        this.balance = this.balance.add(amount);
        this.transactions.add(new TransactionDocument(amount, "DEPOSIT"));
    }

    public void withdraw(BigDecimal amount) {
        if (this.balance.compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }
        this.balance = this.balance.subtract(amount);
        this.transactions.add(new TransactionDocument(amount.negate(), "WITHDRAW"));
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public List<TransactionDocument> getTransactions() { return transactions; }
    public void setTransactions(List<TransactionDocument> transactions) { this.transactions = transactions; }
}
