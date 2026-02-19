package com.course.mongodb.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Document(collection = "customer_summary")
public class CustomerSummaryView {

    @Id
    @Field("customer_id")
    private String customerId;

    @Field("customer_name")
    private String customerName;

    @Field("customer_level")
    private String customerLevel;

    @Field("is_vip")
    private boolean isVip;

    @Field("total_balance")
    private BigDecimal totalBalance;

    @Field("total_investment")
    private BigDecimal totalInvestment;

    @Field("total_loan")
    private BigDecimal totalLoan;

    @Field("account_count")
    private int accountCount;

    @Field("recent_transactions")
    private List<RecentTransaction> recentTransactions;

    @Field("last_updated")
    private Instant lastUpdated;

    public record RecentTransaction(
        String transactionId,
        BigDecimal amount,
        String type,
        Instant timestamp
    ) {}

    public CustomerSummaryView() {
    }

    public CustomerSummaryView(String customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerLevel = "STANDARD";
        this.isVip = false;
        this.totalBalance = BigDecimal.ZERO;
        this.totalInvestment = BigDecimal.ZERO;
        this.totalLoan = BigDecimal.ZERO;
        this.accountCount = 0;
        this.lastUpdated = Instant.now();
    }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getCustomerLevel() { return customerLevel; }
    public void setCustomerLevel(String customerLevel) { this.customerLevel = customerLevel; }
    public boolean isVip() { return isVip; }
    public void setVip(boolean vip) { isVip = vip; }
    public BigDecimal getTotalBalance() { return totalBalance; }
    public void setTotalBalance(BigDecimal totalBalance) { this.totalBalance = totalBalance; }
    public BigDecimal getTotalInvestment() { return totalInvestment; }
    public void setTotalInvestment(BigDecimal totalInvestment) { this.totalInvestment = totalInvestment; }
    public BigDecimal getTotalLoan() { return totalLoan; }
    public void setTotalLoan(BigDecimal totalLoan) { this.totalLoan = totalLoan; }
    public int getAccountCount() { return accountCount; }
    public void setAccountCount(int accountCount) { this.accountCount = accountCount; }
    public List<RecentTransaction> getRecentTransactions() { return recentTransactions; }
    public void setRecentTransactions(List<RecentTransaction> recentTransactions) { this.recentTransactions = recentTransactions; }
    public Instant getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(Instant lastUpdated) { this.lastUpdated = lastUpdated; }
}
