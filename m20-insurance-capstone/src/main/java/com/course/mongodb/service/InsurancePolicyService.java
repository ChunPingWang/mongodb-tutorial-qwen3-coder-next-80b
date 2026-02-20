package com.course.mongodb.service;

import com.course.mongodb.domain.InsurancePolicyDocument;
import com.course.mongodb.repository.InsurancePolicyDocumentRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class InsurancePolicyService {
    
    private final InsurancePolicyDocumentRepository policyRepository;
    
    public InsurancePolicyService(InsurancePolicyDocumentRepository policyRepository) {
        this.policyRepository = policyRepository;
    }
    
    public InsurancePolicyDocument createPolicy(String policyNumber, String customerId, String policyType,
                                               BigDecimal premium, BigDecimal coverageAmount) {
        InsurancePolicyDocument policy = new InsurancePolicyDocument(policyNumber, customerId, policyType, premium, coverageAmount);
        return policyRepository.save(policy);
    }
    
    public Optional<InsurancePolicyDocument> findByPolicyNumber(String policyNumber) {
        return policyRepository.findByPolicyNumber(policyNumber);
    }
    
    public List<InsurancePolicyDocument> findByCustomerId(String customerId) {
        return policyRepository.findByCustomerId(customerId);
    }
}
