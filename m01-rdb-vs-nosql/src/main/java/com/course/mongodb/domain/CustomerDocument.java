package com.course.mongodb.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "customers")
public class CustomerDocument {

    @Id
    private String id;

    @Field("name")
    private String name;

    @Field("idCard")
    private String idCard;

    @Field("createdAt")
    private LocalDateTime createdAt;

    @Field("accounts")
    private List<AccountDocument> accounts = new ArrayList<>();

    public CustomerDocument() {
    }

    public CustomerDocument(String name, String idCard) {
        this.name = name;
        this.idCard = idCard;
        this.createdAt = LocalDateTime.now();
    }

    public void addAccount(AccountDocument account) {
        this.accounts.add(account);
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getIdCard() { return idCard; }
    public void setIdCard(String idCard) { this.idCard = idCard; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public List<AccountDocument> getAccounts() { return accounts; }
    public void setAccounts(List<AccountDocument> accounts) { this.accounts = accounts; }
}
