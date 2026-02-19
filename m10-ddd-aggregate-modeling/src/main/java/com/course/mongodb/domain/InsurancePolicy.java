package com.course.mongodb.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "insurance_policies")
public class InsurancePolicy {

    @Id
    private String id;

    @Field("policy_number")
    private String policyNumber;

    @Field("customer_id")
    private String customerId;

    @Field("product_code")
    private String productCode;

    @Field("product_name")
    private String productName;

    @Field("status")
    private PolicyStatus status;

    @Field("insured")
    private InsuredPerson insured;

    @Field("coverages")
    private List<Coverage> coverages;

    @Field("premium")
    private PremiumInfo premium;

    @Field("effective_date")
    private LocalDateTime effectiveDate;

    @Field("expiry_date")
    private LocalDateTime expiryDate;

    @Field("created_at")
    private LocalDateTime createdAt;

    @Field("updated_at")
    private LocalDateTime updatedAt;

    public enum PolicyStatus {
        PENDING, ACTIVE, EXPIRED, CANCELLED, SUSPENDED
    }

    public record InsuredPerson(
        String name,
        String idCard,
        LocalDateTime birthDate,
        String gender
    ) {}

    public record Coverage(
        String code,
        String name,
        BigDecimal sumInsured,
        BigDecimal premium
    ) {}

    public record PremiumInfo(
        BigDecimal amount,
        String frequency,
        LocalDateTime nextDueDate
    ) {}

    public InsurancePolicy() {
    }

    public InsurancePolicy(String customerId, String productCode, String productName) {
        this.customerId = customerId;
        this.productCode = productCode;
        this.productName = productName;
        this.status = PolicyStatus.PENDING;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public void activate() {
        if (this.status != PolicyStatus.PENDING) {
            throw new IllegalStateException("Can only activate pending policies");
        }
        this.status = PolicyStatus.ACTIVE;
        this.updatedAt = LocalDateTime.now();
    }

    public void cancel() {
        if (this.status != PolicyStatus.ACTIVE) {
            throw new IllegalStateException("Can only cancel active policies");
        }
        this.status = PolicyStatus.CANCELLED;
        this.updatedAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getPolicyNumber() { return policyNumber; }
    public void setPolicyNumber(String policyNumber) { this.policyNumber = policyNumber; }
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public String getProductCode() { return productCode; }
    public void setProductCode(String productCode) { this.productCode = productCode; }
    public PolicyStatus getStatus() { return status; }
    public void setStatus(PolicyStatus status) { this.status = status; }
    public InsuredPerson getInsured() { return insured; }
    public void setInsured(InsuredPerson insured) { this.insured = insured; }
    public List<Coverage> getCoverages() { return coverages; }
    public void setCoverages(List<Coverage> coverages) { this.coverages = coverages; }
    public PremiumInfo getPremium() { return premium; }
    public void setPremium(PremiumInfo premium) { this.premium = premium; }
    public LocalDateTime getEffectiveDate() { return effectiveDate; }
    public void setEffectiveDate(LocalDateTime effectiveDate) { this.effectiveDate = effectiveDate; }
    public LocalDateTime getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDateTime expiryDate) { this.expiryDate = expiryDate; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
