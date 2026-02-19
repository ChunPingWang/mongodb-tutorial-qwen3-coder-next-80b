package com.course.mongodb.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "loan_applications")
public class LoanApplication {

    @Id
    private String id;

    @Field("application_number")
    private String applicationNumber;

    @Field("customer_id")
    private String customerId;

    @Field("loan_amount")
    private BigDecimal loanAmount;

    @Field("loan_term_months")
    private int loanTermMonths;

    @Field("purpose")
    private String purpose;

    @Field("status")
    private ApplicationStatus status;

    @Field("interest_rate")
    private BigDecimal interestRate;

    @Field("monthly_payment")
    private BigDecimal monthlyPayment;

    @Field("coverages")
    private List<LoanCoverage> coverages;

    @Field("created_at")
    private LocalDateTime createdAt;

    @Field("updated_at")
    private LocalDateTime updatedAt;

    public enum ApplicationStatus {
        DRAFT, SUBMITTED, UNDER_REVIEW, APPROVED, REJECTED, CANCELLED
    }

    public record LoanCoverage(
        String type,
        String description,
        BigDecimal sumInsured
    ) {}

    public LoanApplication() {
    }

    public LoanApplication(String customerId, BigDecimal loanAmount, int loanTermMonths, String purpose) {
        this.customerId = customerId;
        this.loanAmount = loanAmount;
        this.loanTermMonths = loanTermMonths;
        this.purpose = purpose;
        this.status = ApplicationStatus.DRAFT;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public void submit() {
        if (this.status != ApplicationStatus.DRAFT) {
            throw new IllegalStateException("Can only submit draft applications");
        }
        this.status = ApplicationStatus.SUBMITTED;
        this.updatedAt = LocalDateTime.now();
    }

    public void approve() {
        if (this.status != ApplicationStatus.UNDER_REVIEW) {
            throw new IllegalStateException("Can only approve applications under review");
        }
        this.status = ApplicationStatus.APPROVED;
        this.updatedAt = LocalDateTime.now();
    }

    public void reject() {
        if (this.status != ApplicationStatus.UNDER_REVIEW) {
            throw new IllegalStateException("Can only reject applications under review");
        }
        this.status = ApplicationStatus.REJECTED;
        this.updatedAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getApplicationNumber() { return applicationNumber; }
    public void setApplicationNumber(String applicationNumber) { this.applicationNumber = applicationNumber; }
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public BigDecimal getLoanAmount() { return loanAmount; }
    public void setLoanAmount(BigDecimal loanAmount) { this.loanAmount = loanAmount; }
    public int getLoanTermMonths() { return loanTermMonths; }
    public void setLoanTermMonths(int loanTermMonths) { this.loanTermMonths = loanTermMonths; }
    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }
    public ApplicationStatus getStatus() { return status; }
    public void setStatus(ApplicationStatus status) { this.status = status; }
    public BigDecimal getInterestRate() { return interestRate; }
    public void setInterestRate(BigDecimal interestRate) { this.interestRate = interestRate; }
    public BigDecimal getMonthlyPayment() { return monthlyPayment; }
    public void setMonthlyPayment(BigDecimal monthlyPayment) { this.monthlyPayment = monthlyPayment; }
    public List<LoanCoverage> getCoverages() { return coverages; }
    public void setCoverages(List<LoanCoverage> coverages) { this.coverages = coverages; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
